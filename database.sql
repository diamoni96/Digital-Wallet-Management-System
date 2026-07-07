CREATE DATABASE digital_wallet;
USE digital_wallet;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) UNIQUE NOT NULL,
    pin VARCHAR(20) NOT NULL,
    balance DOUBLE DEFAULT 0.0
);

CREATE TABLE transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    sender_phone VARCHAR(20),
    receiver_phone VARCHAR(20),
    type VARCHAR(30) NOT NULL,
    amount DOUBLE NOT NULL,
    date_time VARCHAR(50) NOT NULL
);

CREATE TABLE admins (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL
);

INSERT INTO admins (username, password)
VALUES ('admin', '1234');