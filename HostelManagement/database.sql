CREATE DATABASE mess_management;
USE mess_management;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    room_no INT,
    mess_status VARCHAR(20)
);

CREATE TABLE meals (
    meal_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    date DATE,
    meal_type VARCHAR(20),
    FOREIGN KEY (student_id) REFERENCES students(id)
);