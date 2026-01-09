package data_objects;

import managers.FleetManager;
import utils.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Car implements Comparable<Car> {

    public int id;
    public String carCode;
    public String registrationNumber;
    public String brand;
    public String model;
    public int categoryId;
    public String transmission;
    public String fuelType;
    public float dailyRate;
    public String status;

    public Car(String carCode, String registrationNumber, String brand, String model,
               int categoryId, String transmission, String fuelType,
               float dailyRate, String status) {
        this.carCode = carCode;
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.model = model;
        this.categoryId = categoryId;
        this.transmission = transmission;
        this.fuelType = fuelType;
        this.dailyRate = dailyRate;
        this.status = status;
    }

    private Car(String carCode, String registrationNumber, String brand, String model,
               int categoryId, String transmission, String fuelType,
               float dailyRate, String status, int id) {
        this(carCode, registrationNumber, brand, model, categoryId, transmission, fuelType, dailyRate, status);
        this.id = id;
    }

    @Override
    public int compareTo(Car other) {
        int priceComparison = Double.compare(this.dailyRate, other.dailyRate);
        if (priceComparison != 0) {
            return priceComparison;
        }

        int brandComparison = this.brand.compareToIgnoreCase(other.brand);
        if (brandComparison != 0) {
            return brandComparison;
        }

        return this.model.compareToIgnoreCase(other.model);
    }

    public static Car getById(int id) {
        try (Connection conn = Db.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT car.*, carCategory.name as category FROM car INNER JOIN carCategory ON car.categoryId = carCategory.id WHERE car.id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Car c = getDbCar(rs);
                if (c != null) {
                    return c;
                }
            }
        } catch (SQLException e) {
            System.out.println("data_objects.Car not available.");
        }

        return null;
    }

    public static Car create(Car c) {
        try (Connection conn = Db.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO car (code, registrationNumber, brand, model, categoryId, transmission, fuelType, dailyRate, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
                    PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1, c.carCode);
            ps.setString(2, c.registrationNumber);
            ps.setString(3, c.brand);
            ps.setString(4, c.model);
            ps.setInt(5, c.categoryId);
            ps.setString(6, c.transmission.toUpperCase());
            ps.setString(7, c.fuelType.toUpperCase());
            ps.setDouble(8, c.dailyRate);
            ps.setString(9, c.status.toUpperCase());

            ps.executeUpdate();
            int generatedId = 0;
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    generatedId = keys.getInt(1);
                }
            }

            return getById(generatedId);
        } catch (SQLException e) {
            System.out.println("Cannot create car!");
        }

        return null;
    }

    public static Car update(Car c) {
        String sql =
                "UPDATE car SET " +
                        "code = ?, " +
                        "registrationNumber = ?, " +
                        "brand = ?, " +
                        "model = ?, " +
                        "categoryId = ?, " +
                        "transmission = ?, " +
                        "fuelType = ?, " +
                        "dailyRate = ?, " +
                        "status = ? " +
                    "WHERE id = ?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.carCode);
            ps.setString(2, c.registrationNumber);
            ps.setString(3, c.brand);
            ps.setString(4, c.model);
            ps.setInt(5, c.categoryId);
            ps.setString(6, c.transmission.toUpperCase());
            ps.setString(7, c.fuelType.toUpperCase());
            ps.setDouble(8, c.dailyRate);
            ps.setString(9, c.status.toUpperCase());
            ps.setInt(10, c.id);

            ps.executeUpdate();

            return getById(c.id);

        } catch (SQLException e) {
            System.out.println("Cannot update car. Will not continue!");
            return null;
        }
    }

    public static void remove(int id){
        try (Connection conn = Db.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM car WHERE id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Cannot remove car. Will not continue!");
        }
    }

    public static void loadCars(FleetManager fleetManager) {
        try (Connection conn = Db.getConnection()) {
            fleetManager.cars.clear();
            fleetManager.registrationNumbers.clear();
            PreparedStatement ps = conn.prepareStatement("SELECT car.*, carCategory.name as category FROM car INNER JOIN carCategory ON car.categoryId = carCategory.id");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Car c = getDbCar(rs);
                if (c != null) {
                    fleetManager.cars.add(c);
                    fleetManager.registrationNumbers.add(c.registrationNumber);
                }
            }
        } catch (SQLException e) {
            System.out.println("DB not available. Will not continue!");
        }
    }


    private static Car getDbCar(ResultSet dbCar) {
        try {
            return new Car(
                    dbCar.getString("code"),
                    dbCar.getString("registrationNumber"),
                    dbCar.getString("brand"),
                    dbCar.getString("model"),
                    dbCar.getInt("categoryId"),
                    dbCar.getString("transmission"),
                    dbCar.getString("fuelType"),
                    dbCar.getFloat("dailyRate"),
                    dbCar.getString("status"),
                    dbCar.getInt("id")
            );
        } catch (Exception e) {
            return null;
        }
    }
}