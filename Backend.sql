CREATE DATABASE SportsClub;

USE SportsClub;

CREATE TABLE Members (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    gender VARCHAR(10),
    sport VARCHAR(50),
    contact VARCHAR(15)
);