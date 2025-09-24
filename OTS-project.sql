-- Πίνακας Κατηγοριών Φαρμάκων
CREATE TABLE PharmacyCategory (
    id INT PRIMARY KEY,
    name VARCHAR(50) NOT NULL
);

-- Πίνακας Φαρμάκων
CREATE TABLE Pharmacy (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    category_id INT,
    FOREIGN KEY (category_id) REFERENCES PharmacyCategory(id)
);

-- Πίνακας Κινήσεων Αποθήκης
CREATE TABLE WarehouseMovement (
    id INT PRIMARY KEY,
    movement_type VARCHAR(10) NOT NULL, -- 'import' ή 'export'
    pharmacy_id INT,
    quantity INT NOT NULL,
    movement_date DATE NOT NULL,
    FOREIGN KEY (pharmacy_id) REFERENCES Pharmacy(id)
);

-- Κατηγορίες φαρμάκων
INSERT INTO PharmacyCategory (id, name) VALUES (1, 'Painkiller');
INSERT INTO PharmacyCategory (id, name) VALUES (2, 'Antibiotics');
INSERT INTO PharmacyCategory (id, name) VALUES (3, 'Supplements');

-- Φάρμακα
INSERT INTO Pharmacy (id, name, price, stock, category_id) VALUES (100, 'Panadol', 5.0, 400, 1);
INSERT INTO Pharmacy (id, name, price, stock, category_id) VALUES (201, 'Amoxicillin', 7.5, 80, 2);
INSERT INTO Pharmacy (id, name, price, stock, category_id) VALUES (301, 'Creatine', 5.0, 100, 3);

-- Κινήσεις
INSERT INTO WarehouseMovement (id, movement_type, pharmacy_id, quantity, movement_date) VALUES (1, 'export', 100, 50, '2025-09-21');
INSERT INTO WarehouseMovement (id, movement_type, pharmacy_id, quantity, movement_date) VALUES (2, 'import', 201, 30, '2025-09-20');
