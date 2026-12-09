CREATE DATABASE IF NOT EXISTS course_registration;
USE course_registration;

CREATE TABLE IF NOT EXISTS students (
 id INT PRIMARY KEY AUTO_INCREMENT,
 name VARCHAR(100) NOT NULL,
 email VARCHAR(120) NOT NULL UNIQUE,
 password CHAR(64) NOT NULL,
 mobile VARCHAR(10) NOT NULL,
 role ENUM('STUDENT','ADMIN') NOT NULL DEFAULT 'STUDENT',
 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS courses (
 id INT PRIMARY KEY AUTO_INCREMENT,
 name VARCHAR(150) NOT NULL,
 instructor VARCHAR(100) NOT NULL,
 duration INT NOT NULL,
 total_seats INT NOT NULL,
 available_seats INT NOT NULL,
 CHECK (duration > 0),
 CHECK (total_seats >= 0),
 CHECK (available_seats >= 0),
 CHECK (available_seats <= total_seats)
);

CREATE TABLE IF NOT EXISTS registrations (
 id INT PRIMARY KEY AUTO_INCREMENT,
 student_id INT NOT NULL,
 course_id INT NOT NULL,
 registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
 CONSTRAINT fk_registration_student FOREIGN KEY(student_id) REFERENCES students(id),
 CONSTRAINT fk_registration_course FOREIGN KEY(course_id) REFERENCES courses(id),
 CONSTRAINT uq_student_course UNIQUE(student_id,course_id)
);

-- Demo admin password is admin123 (stored as SHA-256).
INSERT IGNORE INTO students(name,email,password,mobile,role)
VALUES('System Administrator','admin@college.com','240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9','9999999999','ADMIN');

INSERT INTO courses(name,instructor,duration,total_seats,available_seats) VALUES
('Java Programming','Prof. Sharma',8,40,40),
('Web Development','Prof. Mehta',6,35,35),
('Database Management Systems','Prof. Patil',7,30,30),
('Python for Data Science','Prof. Kulkarni',10,25,25),
('Cloud Computing Fundamentals','Prof. Desai',6,30,30);
