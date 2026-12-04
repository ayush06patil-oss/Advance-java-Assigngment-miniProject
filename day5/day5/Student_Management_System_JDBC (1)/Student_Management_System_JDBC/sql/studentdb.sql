CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    age INT,
    course VARCHAR(50),
    marks DOUBLE
);

-- Optional sample records
INSERT IGNORE INTO students (id, name, email, age, course, marks) VALUES
(1, 'Rahul Sharma', 'rahul@gmail.com', 20, 'Computer Engineering', 85.5),
(2, 'Priya Patel', 'priya@gmail.com', 21, 'Information Technology', 91.0),
(3, 'Amit Shah', 'amit@gmail.com', 22, 'Computer Engineering', 78.5);

SELECT * FROM students;
