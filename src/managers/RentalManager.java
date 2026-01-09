package managers;

import java.util.ArrayList;

import data_objects.*;

public class RentalManager {
    public ArrayList<Rental> rentals;

    public RentalManager() {
        this.rentals = new ArrayList<>();
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public Rental getRentalById(int id) {
        for (Rental r : rentals) {
            if (r.id == id) return r;
        }
        return null;
    }

    public ArrayList<Rental> getRentalsByUserId(int userId) {
        ArrayList<Rental> list = new ArrayList<>();
        for (Rental r : rentals) {
            if (r.user.id == userId) {
                list.add(r);
            }
        }
        return list;
    }

    public ArrayList<Rental> getRentalsByUser(User user) {
        ArrayList<Rental> list = new ArrayList<>();
        for (Rental r : rentals) {
            if (r.user.id == user.id) {
                list.add(r);
            }
        }
        return list;
    }


    public void listRentals() {
        if (rentals.isEmpty()) {
            System.out.println("No rentals found.");
            return;
        }

        System.out.println("\n===== ALL RENTALS =====");

        for (Rental r : rentals) {
            String state = r.returned ? "RETURNED" : "ACTIVE";

            System.out.println(
                    "data_objects.Rental ID: " + r.id +
                            " | data_objects.Car: " + r.car.brand + " " + r.car.model +
                            " | Code: " + r.car.carCode +
                            " | data_objects.User: " + r.user.name +
                            " | From: " + r.startDate +
                            " | To: " + r.endDate +
                            " | Price: " + r.totalPrice +
                            " | Status: " + state
            );
        }
    }
}