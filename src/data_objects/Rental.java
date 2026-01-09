package data_objects;

import managers.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import utils.*;
import interfaces.*;

public class Rental {

    public int id;
    public User user;
    public Car car;
    public Date startDate;
    public Date endDate;
    public float totalPrice;
    public boolean returned;

    public Rental(User user, Car car, Date startDate, Date endDate) {
        this.user = user;
        this.car = car;
        this.startDate = startDate;
        this.endDate = endDate;
        this.returned = false; // DEFAULT STATE
        calculatePrice();
    }

    private Rental(User user, Car car, Date startDate, Date endDate, int id) {
        this(user, car, startDate, endDate);
        this.id = id;
    }



    public static Rental getById(int id, UserManager um, FleetManager fleetManager) {
        try (Connection conn = Db.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("select * from rental where id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Rental r = getDbRental(rs, um, fleetManager);
                if (r != null) {
                    return r;
                }
            }
        } catch (SQLException e) {
            System.out.println("data_objects.Car not available.");
        }

        return null;
    }

    public static Rental create(Rental r, UserManager um, FleetManager fleetManager) {
        try (Connection conn = Db.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO rental (userId, carId, startDate, endDate, totalAmount, returned) VALUES (?, ?, ?, ?, ?, ?)",
                    PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setInt(1, r.user.id);
            ps.setInt(2, r.car.id);
            ps.setDate(3, new java.sql.Date(r.startDate.getTime()));
            ps.setDate(4, new java.sql.Date(r.endDate.getTime()));
            ps.setDouble(5, r.totalPrice);
            ps.setBoolean(6, r.returned);

            ps.executeUpdate();


            int generatedId = 0;
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    generatedId = keys.getInt(1);
                }
            }

            return getById(generatedId, um, fleetManager);
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Cannot save rental!");
        }

        return null;
    }

    public static Rental update(Rental r, UserManager um, FleetManager fleetManager) {
        String sql =
                "UPDATE rental " +
                    "SET " +
                        "userId = ?, " +
                        "carId = ?, " +
                        "startDate = ?, " +
                        "endDate = ?, " +
                        "totalAmount = ?, " +
                        "returned = ? "+
                    "WHERE id = ?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, r.user.id);
            ps.setInt(2, r.car.id);
            ps.setDate(3, new java.sql.Date(r.startDate.getTime()));
            ps.setDate(4, new java.sql.Date(r.endDate.getTime()));
            ps.setFloat(5, r.totalPrice);
            ps.setBoolean(6, r.returned);
            ps.setInt(7, r.id);

            ps.executeUpdate();

            return getById(r.id, um, fleetManager);

        } catch (SQLException e) {
            System.out.println("Cannot update data_objects.Rental.");
            return null;
        }
    }

    public static void loadRentals(RentalManager rm, UserManager um, FleetManager fleetManager) {
        try (Connection conn = Db.getConnection()) {
            rm.rentals.clear();
            PreparedStatement ps = conn.prepareStatement("SELECT * from rental");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Rental r = getDbRental(rs, um, fleetManager);
                rm.rentals.add(r);
            }
        } catch (SQLException e) {
            System.out.println("DB not available. Will not continue!");
        }
    }


    private static Rental getDbRental(ResultSet dbRental, UserManager um, FleetManager fleetManager) {
        try {
            int rentalId = dbRental.getInt("id");
            int userId = dbRental.getInt("userId");
            int carId = dbRental.getInt("carId");

            Date startDate = new Date(dbRental.getDate("startDate").getTime());
            Date endDate = new Date(dbRental.getDate("endDate").getTime());

            float totalPrice = dbRental.getFloat("totalAmount");
            boolean returned = dbRental.getBoolean("returned");

            User user = um.getUserById(userId);
            Car car = fleetManager.getCarById(carId);

            if (user == null || car == null) return null;

            Rental r = new Rental(user, car, startDate, endDate, rentalId);


            r.totalPrice = totalPrice;
            r.returned = returned;

            return r;
        } catch (SQLException e) {
            System.out.println("DB not available. Will not continue!");
            return null;
        }
    }

    private void calculatePrice() {
        long days = Helpers.getDaysBetween(startDate, endDate);
        if (days < 1) days = 1;
        this.totalPrice = days * car.dailyRate;
    }
}