CREATE DATABASE hostel;
USE hostel;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    room_no INT
);

CREATE TABLE dayout (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    out_date DATE,
    in_date DATE
);

