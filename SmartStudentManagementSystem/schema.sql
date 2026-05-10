-- Create the database if it doesn't exist
CREATE DATABASE IF NOT EXISTS smart_student_management;

-- Use the database
USE smart_student_management;

-- Create the students table
CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL,
    course VARCHAR(100) NOT NULL,
    semester INT NOT NULL,
    marks DOUBLE NOT NULL,
    grade VARCHAR(5),
    attendance DOUBLE NOT NULL,
    attendance_status VARCHAR(20)
);
