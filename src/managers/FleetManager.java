package managers;

import exceptions.CarCurrentlyRentedException;
import exceptions.DuplicateCarException;
import exceptions.InvalidInputException;

import java.util.ArrayList;
import java.util.HashSet;

import data_objects.*;

public class FleetManager {

    public ArrayList<Car> cars;
    public HashSet<String> registrationNumbers;

    public FleetManager() {
        this.cars = new ArrayList<>();
        this.registrationNumbers = new HashSet<>();
    }

    public void addCar(Car car) throws InvalidInputException, DuplicateCarException {
        if (getCarByCode(car.carCode) != null) {
            throw new DuplicateCarException("A car with this code already exists!");
        }

        if (!registrationNumbers.add(car.registrationNumber)) {
            throw new DuplicateCarException("A car with this registration number already exists!");
        }

        cars.add(car);
    }

    public void removeCar(Car car, RentalManager rentalManager) throws CarCurrentlyRentedException {
        for (Rental r : rentalManager.rentals) {
            if (r.car.carCode.equalsIgnoreCase(car.carCode)) {
                throw new CarCurrentlyRentedException("Cannot remove car — it is currently rented or appears in rental history.");
            }
        }

        cars.remove(car);
        registrationNumbers.remove(car.registrationNumber);
    }

    public void printAllCars() {
        if (cars.isEmpty()) {
            System.out.println("No cars in fleet.");
            return;
        }

        System.out.println("\nCars in fleet:");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-8s %-12s %-12s %-12s %-10s %-12s %-10s %-8s%n %-12s",
                "Code", "RegNumber", "Brand", "Model", "Category", "Transmission", "Fuel", "Rate", "Status");

        for (Car car : cars) {
            System.out.printf("%-8s %-12s %-12s %-12s %-10d %-12s %-10s %.2f (%s)%n",
                    car.carCode,
                    car.registrationNumber,
                    car.brand,
                    car.model,
                    car.categoryId,
                    car.transmission,
                    car.fuelType,
                    car.dailyRate,
                    car.status
            );
        }

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Total cars: " + cars.size());
    }

    public Car getCarByCode(String code) {
        for (Car c : cars) {
            if (c.carCode.equalsIgnoreCase(code)) return c;
        }
        return null;
    }

    public Car getCarById(int id) {
        for (Car car : cars) {
            if (car.id == id) {
                return car;
            }
        }
        return null;
    }

    public void filterByBrand(String brand) {
        for (Car c : cars) {
            if (c.brand.equalsIgnoreCase(brand)) {
                System.out.println(c.brand + " " + c.model);
            }
        }
    }

    public void filterByFuelType(String fuel) {
        for (Car c : cars) {
            if (c.fuelType.equalsIgnoreCase(fuel)) {
                System.out.println(c.brand + " " + c.model);
            }
        }
    }

    public void filterByTransmission(String transmission) {
        for (Car c : cars) {
            if (c.transmission.equalsIgnoreCase(transmission)) {
                System.out.println(c.brand + " " + c.model);
            }
        }
    }

    public void filterByStatus(String status) {
        for (Car c : cars) {
            if (c.status.equalsIgnoreCase(status)) {
                System.out.println(c.brand + " " + c.model);
            }
        }
    }

    public void filterByCategory(String categoryName) {
        CarCategory category = Metadata.findCarCategoryByName(categoryName);
        for (Car c : cars) {
            if (c.categoryId == category.id) {
                System.out.println(c.brand + " " + c.model);
            }
        }
    }
}