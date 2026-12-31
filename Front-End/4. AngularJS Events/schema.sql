CREATE DATABASE IF NOT EXISTS jala_db;
USE jala_db;

CREATE TABLE IF NOT EXISTS students (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(120) NOT NULL,
  course VARCHAR(80) NOT NULL
);

INSERT INTO students (name, email, course) VALUES
  ('Aarav Sharma', 'aarav@example.com', 'Full Stack'),
  ('Priya Nair', 'priya@example.com', 'MERN Stack'),
  ('Rohan Das', 'rohan@example.com', 'QA Automation');
