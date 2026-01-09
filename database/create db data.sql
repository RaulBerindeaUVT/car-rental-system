USE CarRentalSystem;

INSERT INTO carCategory (name)
VALUES ('ECONOMY'),
       ('COMPACT'),
       ('MIDSIZE'),
       ('FULLSIZE'),
       ('SUV'),
       ('LUXURY'),
       ('VAN'),
       ('PICKUP');

INSERT INTO car (code,
                 registrationNumber,
                 brand,
                 model,
                 categoryId,
                 transmission,
                 fuelType,
                 dailyRate,
                 status)
VALUES ('CAR-001', 'TM 01 ABC', 'Toyota', 'Corolla', 2, 'Automatic', 'PETROL', 45.00, 'AVAILABLE'),
       ('CAR-002', 'TM 02 XYZ', 'Honda', 'Civic', 2, 'Manual', 'PETROL', 42.00, 'AVAILABLE'),
       ('CAR-003', 'TM 03 QWE', 'Ford', 'Focus', 3, 'Automatic', 'DIESEL', 50.00, 'TAKEN'),
       ('CAR-004', 'TM 04 RTY', 'BMW', '320i', 6, 'Automatic', 'PETROL', 120.00, 'AVAILABLE'),
       ('CAR-005', 'TM 05 ASD', 'Audi', 'A4', 6, 'Automatic', 'DIESEL', 110.00, 'AVAILABLE'),
       ('CAR-006', 'TM 06 FGH', 'Volkswagen', 'Golf', 2, 'Manual', 'PETROL', 41.00, 'TAKEN'),
       ('CAR-007', 'TM 07 ZXC', 'Mercedes', 'C200', 6, 'Automatic', 'PETROL', 130.00, 'AVAILABLE'),
       ('CAR-008', 'TM 08 VBN', 'Skoda', 'Octavia', 3, 'Manual', 'DIESEL', 48.00, 'AVAILABLE'),
       ('CAR-009', 'TM 09 HJK', 'Hyundai', 'Elantra', 3, 'Automatic', 'PETROL', 47.00, 'TAKEN'),
       ('CAR-010', 'TM 10 UIO', 'Kia', 'Sportage', 5, 'Automatic', 'DIESEL', 70.00, 'TAKEN'),
       ('CAR-011', 'TM 11 MNB', 'Dacia', 'Duster', 5, 'Manual', 'PETROL', 55.00, 'AVAILABLE'),
       ('CAR-012', 'TM 12 PLM', 'Renault', 'Clio', 1, 'Manual', 'PETROL', 34.00, 'AVAILABLE'),
       ('CAR-013', 'TM 13 BGT', 'Nissan', 'Qashqai', 5, 'Automatic', 'PETROL', 76.00, 'TAKEN'),
       ('CAR-014', 'TM 14 POI', 'Volvo', 'XC40', 5, 'Automatic', 'PETROL', 95.00, 'AVAILABLE'),
       ('CAR-015', 'TM 15 LKM', 'Peugeot', '208', 1, 'Manual', 'PETROL', 32.00, 'AVAILABLE'),
       ('CAR-016', 'TM 16 QAZ', 'Mazda', '3', 2, 'Automatic', 'PETROL', 46.00, 'AVAILABLE'),
       ('CAR-017', 'TM 17 WSX', 'Mazda', 'CX-5', 5, 'Automatic', 'PETROL', 82.00, 'AVAILABLE'),
       ('CAR-018', 'TM 18 EDC', 'Opel', 'Astra', 2, 'Manual', 'PETROL', 38.00, 'TAKEN'),
       ('CAR-019', 'TM 19 RFV', 'Seat', 'Leon', 3, 'Manual', 'PETROL', 45.00, 'AVAILABLE'),
       ('CAR-020', 'TM 20 TGB', 'Tesla', 'Model 3', 6, 'Automatic', 'ELECTRIC', 150.00, 'AVAILABLE'),
       ('CAR-021', 'TM 21 YHN', 'Toyota', 'RAV4', 5, 'Automatic', 'HYBRID', 90.00, 'AVAILABLE'),
       ('CAR-022', 'TM 22 UJM', 'Honda', 'Accord', 3, 'Automatic', 'PETROL', 60.00, 'AVAILABLE'),
       ('CAR-023', 'TM 23 IKJ', 'Ford', 'Kuga', 5, 'Manual', 'DIESEL', 65.00, 'AVAILABLE'),
       ('CAR-024', 'TM 24 NML', 'Skoda', 'Fabia', 1, 'Manual', 'PETROL', 30.00, 'AVAILABLE');

INSERT INTO user (id, name, email, password, role)
VALUES (1, 'Admin', 'admin@gmail.com', 'admin123', 1),
       (2, 'Customer', 'customer@gmail.com', 'pass', 0),
       (3, 'Ion Popescu', 'ion.popescu@gmail.com', 'parola123', 0),
       (4, 'Maria Ionescu', 'maria.ionescu@gmail.com', 'secret', 0),
       (5, 'Andrei Georgescu', 'andrei.geo@gmail.com', 'andrei2024', 0),
       (6, 'Elena Stan', 'elena.stan@gmail.com', 'elena12', 1),
       (7, 'Vlad Dobre', 'vlad.dobre@gmail.com', 'dobre321', 0);
ALTER TABLE user
    AUTO_INCREMENT = 8;


INSERT INTO rental (id, userId, carId, startDate, endDate, totalAmount, returned)
VALUES (1,
        2,
        (SELECT id FROM car WHERE code = 'CAR-012'),
        '2025-12-04',
        '2025-12-06',
        70.00,
        TRUE),
       (2,
        3,
        (SELECT id FROM car WHERE code = 'CAR-007'),
        '2026-01-05',
        '2026-01-08',
        390.00,
        TRUE),
       (3,
        4,
        (SELECT id FROM car WHERE code = 'CAR-009'),
        '2025-04-06',
        '2025-04-10',
        188.00,
        FALSE);