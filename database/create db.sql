CREATE DATABASE  CarRentalSystem;
USE CarRentalSystem;

CREATE TABLE carCategory(
    id MEDIUMINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(30) NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE car (
    id MEDIUMINT NOT NULL AUTO_INCREMENT,
    code VARCHAR(8) NOT NULL,
    registrationNumber VARCHAR(10) NOT NULL,
    brand VARCHAR(20) NOT NULL,
    model VARCHAR(20) NOT NULL,
    categoryId MEDIUMINT NOT NULL,
    transmission VARCHAR(20) NOT NULL,
    fuelType VARCHAR(20) NOT NULL,
    dailyRate decimal(5,2) NOT NULL,
    status VARCHAR(20) NOT NULL,

    PRIMARY KEY (id),
    FOREIGN KEY (categoryId) REFERENCES carCategory(id)
);

CREATE TABLE user (
    id MEDIUMINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL,
    password VARCHAR(255) NOT NULL,
    role INT NOT NULL,

    PRIMARY KEY (id),
    UNIQUE KEY uk_user_email (email)
);

CREATE TABLE rental (
    id MEDIUMINT NOT NULL AUTO_INCREMENT,
    userId MEDIUMINT NOT NULL,
    carId MEDIUMINT NOT NULL,

    startDate DATE NOT NULL,
    endDate DATE NOT NULL,

    totalAmount DECIMAL(9,2) NOT NULL,

    returned BOOLEAN NOT NULL DEFAULT FALSE,

    PRIMARY KEY (id),
    FOREIGN KEY (userId) REFERENCES user(id),
    FOREIGN KEY (carId) REFERENCES car(id),

    CHECK (endDate >= startDate)
);

CREATE INDEX idx_rental_user ON rental(userId);
CREATE INDEX idx_rental_car ON rental(carId);
