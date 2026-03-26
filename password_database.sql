CREATE DATABASE password_db;

USE password_db;

CREATE TABLE accounts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    website VARCHAR(50),
    username VARCHAR(50),
    password VARCHAR(50)
);
