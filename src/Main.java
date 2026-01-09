import data_objects.*;
import exceptions.CarCurrentlyRentedException;
import exceptions.DuplicateCarException;
import exceptions.InvalidInputException;
import managers.FleetManager;
import managers.RentalManager;
import managers.UserManager;
import utils.Db;
import utils.Helpers;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = Db.getConnection()) {
            System.out.println("Connected! DB: " + conn.getCatalog());
        } catch (SQLException e) {
            System.out.println("DB not available. Will not continue!");

            return;
        }

        Scanner scanner = new Scanner(System.in);

        FleetManager fleetManager = new FleetManager();
        UserManager userManager = new UserManager();
        RentalManager rentalManager = new RentalManager();

        Car.loadCars(fleetManager);
        User.loadUsers(userManager);
        Rental.loadRentals(rentalManager, userManager, fleetManager);
        Metadata.load();
        User loggedInUser = null;

        while (loggedInUser == null) {
            System.out.println("\n===== LOGIN =====");
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();

            loggedInUser = userManager.findUser(email, password);

            if (loggedInUser == null) {
                System.out.println("Invalid credentials. Try again.\n");
            }
        }

        System.out.println("\nLogged in as: " + loggedInUser.name);
        System.out.println(loggedInUser.role == 1 ? "Role: EMPLOYEE" : "Role: CUSTOMER");

        boolean running = true;

        while (running) {
            if (loggedInUser.role == 1) {
                System.out.println("\n===== EMPLOYEE MENU =====");
                System.out.println("1. Add a car");
                System.out.println("2. List all cars");
                System.out.println("3. Filter cars");
                System.out.println("4. View all rentals");
                System.out.println("5. Remove a car");
                System.out.println("6. View rentals for a customer");
                System.out.println("7. Exit");
            } else {
                System.out.println("\n===== CUSTOMER MENU =====");
                System.out.println("1. Rent a car");
                System.out.println("2. Return a car");
                System.out.println("3. View my rentals");
                System.out.println("4. Exit");
            }

            String option = scanner.nextLine();

            if (loggedInUser.role == 1) {

                switch (option) {

                    case "1": //Add a car
                        boolean cancelled = false;

                        String carCode = "";
                        String registrationNumber = "";
                        String brand = "";
                        String model = "";
                        int categoryId = 0;
                        String transmission = "";
                        String fuelType = "";
                        float dailyRate = 0.0f;
                        String status = "";

                        while (true) {
                            try {
                                System.out.println("Enter data_objects.Car Code (CAR-123) or Q to cancel:");
                                carCode = scanner.nextLine().trim();
                                if (carCode.equalsIgnoreCase("Q")) { cancelled = true; break; }
                                if (!carCode.matches("^CAR-\\d{3}$")) {
                                    throw new InvalidInputException("Invalid car code format.");
                                }
                                break;
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        if (cancelled) break;

                        while (true) {
                            try {
                                System.out.println("Enter Registration Number (e.g. TM 23 ABC) or Q to cancel:");
                                registrationNumber = scanner.nextLine().trim().toUpperCase();
                                if (registrationNumber.equalsIgnoreCase("Q")) { cancelled = true; break; }
                                if (!registrationNumber.matches("^[A-Z]{2}\\s?[0-9]{2,3}\\s?[A-Z]{3}$")) {
                                    throw new InvalidInputException("Invalid registration number format.");
                                }
                                break;
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        if (cancelled) break;

                        while (true) {
                            try {
                                System.out.println("Enter brand or Q to cancel:");
                                brand = scanner.nextLine().trim();
                                if (brand.equalsIgnoreCase("Q")) { cancelled = true; break; }
                                if (brand.isBlank()) {
                                    throw new InvalidInputException("Brand cannot be empty.");
                                }
                                break;
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        if (cancelled) break;

                        while (true) {
                            try {
                                System.out.println("Enter model or Q to cancel:");
                                model = scanner.nextLine().trim();
                                if (model.equalsIgnoreCase("Q")) { cancelled = true; break; }
                                if (model.isBlank()) {
                                    throw new InvalidInputException("Model cannot be empty.");
                                }
                                break;
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        if (cancelled) break;

                        while (true) {
                            try {
                                System.out.println("Enter category (ECONOMY, COMPACT, MIDSIZE, FULLSIZE, SUV, LUXURY, VAN, PICKUP) or Q to cancel:");
                                String categoryName = scanner.nextLine().trim().toUpperCase();
                                if (categoryName.equalsIgnoreCase("Q")) { cancelled = true; break; }
                                if (!categoryName.matches("^(ECONOMY|COMPACT|MIDSIZE|FULLSIZE|SUV|LUXURY|VAN|PICKUP)$")) {
                                    throw new InvalidInputException("Invalid category.");
                                }
                                CarCategory category = Metadata.findCarCategoryByName(categoryName);
                                categoryId = category.id;
                                break;
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        if (cancelled) break;

                        while (true) {
                            try {
                                System.out.println("Enter transmission or Q to cancel:");
                                transmission = scanner.nextLine().trim();
                                if (transmission.equalsIgnoreCase("Q")) { cancelled = true; break; }
                                if (transmission.isBlank()) {
                                    throw new InvalidInputException("Transmission cannot be empty.");
                                }
                                break;
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        if (cancelled) break;

                        while (true) {
                            try {
                                System.out.println("Enter fuel type (PETROL, DIESEL, HYBRID, ELECTRIC, GAS) or Q to cancel:");
                                fuelType = scanner.nextLine().trim().toUpperCase();
                                if (fuelType.equalsIgnoreCase("Q")) { cancelled = true; break; }
                                if (!fuelType.matches("^(PETROL|DIESEL|HYBRID|ELECTRIC|GAS)$")) {
                                    throw new InvalidInputException("Invalid fuel type.");
                                }
                                break;
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        if (cancelled) break;

                        while (true) {
                            System.out.println("Enter daily rate or Q to cancel:");
                            String input = scanner.nextLine().trim();
                            if (input.equalsIgnoreCase("Q")) { cancelled = true; break; }
                            try {
                                dailyRate = Float.parseFloat(input);
                                if (dailyRate < 0) {
                                    throw new InvalidInputException("Daily rate cannot be negative.");
                                }
                                break;
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid number.");
                            }
                        }
                        if (cancelled) break;

                        while (true) {
                            try {
                                System.out.println("Enter status (available/taken) or Q to cancel:");
                                status = scanner.nextLine().trim().toLowerCase();
                                if (status.equalsIgnoreCase("Q")) { cancelled = true; break; }
                                if (!status.equals("available") && !status.equals("taken")) {
                                    throw new InvalidInputException("Status must be available or taken.");
                                }
                                break;
                            } catch (InvalidInputException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        if (cancelled) break;

                        try {
                            Car car = new Car(carCode, registrationNumber, brand, model, categoryId, transmission, fuelType, dailyRate, status);
                            fleetManager.addCar(car);
                            Car.create(car);
                            System.out.println("data_objects.Car added successfully.");
                        } catch (DuplicateCarException | InvalidInputException e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case "2"://Print all cars
                        fleetManager.printAllCars();
                        break;

                    case "3"://Filter cars
                        System.out.println("\nFilter by:");
                        System.out.println("1. Brand");
                        System.out.println("2. Fuel Type");
                        System.out.println("3. Transmission");
                        System.out.println("4. Status");
                        System.out.println("5. Category");
                        System.out.println("6. Cancel");

                        String filterOption = scanner.nextLine();

                        switch (filterOption) {
                            case "1":
                                System.out.println("Enter brand:");
                                fleetManager.filterByBrand(scanner.nextLine());
                                break;
                            case "2":
                                System.out.println("Enter fuel type:");
                                fleetManager.filterByFuelType(scanner.nextLine());
                                break;
                            case "3":
                                System.out.println("Enter transmission:");
                                fleetManager.filterByTransmission(scanner.nextLine());
                                break;
                            case "4":
                                System.out.println("Enter status:");
                                fleetManager.filterByStatus(scanner.nextLine());
                                break;
                            case "5":
                                System.out.println("Enter category:");
                                fleetManager.filterByCategory(scanner.nextLine());
                                break;
                            default:
                                System.out.println("Cancelled.");
                        }
                        break;

                    case "4"://List rentals
                        rentalManager.listRentals();
                        break;

                    case "5"://Remove car
                        System.out.println("Enter car code to remove:");
                        String code = scanner.nextLine();

                        Car car = fleetManager.getCarByCode(code);
                        if (car == null) {
                            System.out.println("data_objects.Car not found.");
                        } else {
                            try {
                                fleetManager.removeCar(car, rentalManager);
                                Car.remove(car.id);
                                System.out.println("data_objects.Car removed.");
                            } catch (CarCurrentlyRentedException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        break;

                    case "6":
                        System.out.println("Enter user ID:");
                        int userId;
                        try {
                            userId = Integer.parseInt(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid number.");
                            break;
                        }
                        ArrayList<Rental> rl = rentalManager.getRentalsByUserId(userId);

                        if (rl.isEmpty()) {
                            System.out.println("No rentals for this user.");
                        } else {
                            System.out.println("\n===== RENTALS FOR USER " + userId + " =====");
                            for (Rental r : rl) {
                                System.out.println("data_objects.Rental ID: " + r.id +
                                        " | " + r.car.brand + " " + r.car.model +
                                        " | From: " + r.startDate + " To: " + r.endDate +
                                        " | Price: " + r.totalPrice);
                            }
                        }
                        break;

                    case "7":
                        System.out.println("Exiting...");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } else {

                switch (option) {
                    case "1"://RENT A CAR
                        System.out.println("\nHow do you want to select a car?");
                        System.out.println("1. View all AVAILABLE cars");
                        System.out.println("2. Search by brand/model");
                        System.out.println("3. Cancel");

                        String selectType = scanner.nextLine();
                        if (selectType.equalsIgnoreCase("q")) break;
                        ArrayList<Car> availableCars = new ArrayList<>();

                        if (selectType.equals("1")) {
                            for (Car c : fleetManager.cars) {
                                if (c.status.equalsIgnoreCase("available")) availableCars.add(c);
                            }
                        } else if (selectType.equals("2")) {
                            System.out.println("Enter brand or model:");
                            String search = scanner.nextLine().trim().toLowerCase();
                            if (search.equalsIgnoreCase("q")) break;
                            for (Car c : fleetManager.cars) {
                                if (c.status.equalsIgnoreCase("available") &&
                                        (c.brand.toLowerCase().contains(search) || c.model.toLowerCase().contains(search))) {
                                    availableCars.add(c);
                                }
                            }
                        } else {
                            break;
                        }

                        if (availableCars.isEmpty()) {
                            System.out.println("No cars match your selection.");
                            break;
                        }

                        System.out.println("\nAvailable Cars:");
                        for (int i = 0; i < availableCars.size(); i++) {
                            Car c = availableCars.get(i);
                            System.out.println((i + 1) + ". " + c.brand + " " + c.model + " (" + c.categoryId + ")");
                        }

                        System.out.println("Choose a car by number or press Q to cancel:");
                        int index;
                        try {
                            String chosen = scanner.nextLine().trim();
                            if (chosen.equalsIgnoreCase("q")) break;
                            index = Integer.parseInt(chosen) - 1;
                            if (index < 0 || index >= availableCars.size()) {
                                System.out.println("Invalid choice.");
                                break;
                            }
                        } catch (Exception e) {
                            System.out.println("Invalid number.");
                            break;
                        }

                        Car selectedCar = availableCars.get(index);

                        Date startDate;
                        Date endDate;

                        try {
                            System.out.println("Enter start date (YYYY-MM-DD) or Q to cancel:");
                            String sd = scanner.nextLine().trim();
                            if (sd.equalsIgnoreCase("q")) break;
                            startDate = Helpers.parseToUtilDate(sd);

                            System.out.println("Enter end date (YYYY-MM-DD) or  Q to cancel:");
                            String ed = scanner.nextLine().trim();
                            if (ed.equalsIgnoreCase("q")) break;
                            endDate = Helpers.parseToUtilDate(ed);

                            if (endDate.before(startDate)) {
                                System.out.println("End date must be after start date.");
                                break;
                            }

                        } catch (Exception e) {
                            System.out.println("Invalid date format.");
                            break;
                        }

                        Rental rental = new Rental(loggedInUser, selectedCar, startDate, endDate);

                        selectedCar.status = "TAKEN";

                        Car.update(selectedCar);
                        Car.loadCars(fleetManager);
                        Rental newRental = Rental.create(rental, userManager, fleetManager);
                        rentalManager.addRental(newRental);

                        System.out.println("\ndata_objects.Rental created successfully!");
                        System.out.println("Total price: " + rental.totalPrice + " EUR");
                        break;

                    case "2"://REturn car
                        System.out.println("Enter rental ID to return or Q to cancel:");
                        String rentalInput = scanner.nextLine().trim();

                        if (rentalInput.equalsIgnoreCase("q")) break;

                        int rentalId;
                        try {
                            rentalId = Integer.parseInt(rentalInput);
                        } catch (Exception e) {
                            System.out.println("Invalid number.");
                            break;
                        }

                        Rental r = rentalManager.getRentalById(rentalId);

                        if (r == null) {
                            System.out.println("data_objects.Rental not found.");
                            break;
                        }

                        if (r.returned){
                            System.out.println("data_objects.Rental already returned!");
                            break;
                        }

                        if (r.user.id != loggedInUser.id) {
                            System.out.println("You cannot return someone else's car!");
                            break;
                        }

                        r.returned = true;
                        r.car.status = "AVAILABLE";
                        Car.update(r.car);
                        Rental.update(r, userManager, fleetManager);
                        Car.loadCars(fleetManager);
                        Rental.loadRentals(rentalManager, userManager, fleetManager);

                        System.out.println("data_objects.Car returned successfully!");
                        break;

                    case "3":
                        ArrayList<Rental> list = rentalManager.getRentalsByUser(loggedInUser);

                        if (list.isEmpty()) {
                            System.out.println("You have no rentals.");
                        } else {
                            System.out.println("\n===== YOUR RENTALS =====");
                            for (Rental r2 : list) {
                                System.out.println("data_objects.Rental ID: " + r2.id +
                                        " | " + r2.car.brand + " " + r2.car.model +
                                        " | From: " + r2.startDate + " To: " + r2.endDate +
                                        " | Price: " + r2.totalPrice + " | Status: " + Helpers.printFriendlyReturnedStatus(r2.returned));
                            }
                        }
                        break;

                    case "4":
                        System.out.println("Goodbye!");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            }
        }

        scanner.close();
    }
}