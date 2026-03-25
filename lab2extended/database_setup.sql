-- Create database if it doesn't exist
CREATE DATABASE IF NOT EXISTS mushroo;

-- Use the database
USE mushroo;

-- Create bicycle_rentals table
CREATE TABLE IF NOT EXISTS bicycle_rentals (
    id INT AUTO_INCREMENT PRIMARY KEY,
    start_time INT NOT NULL,
    end_time INT NOT NULL,
    total_hours INT NOT NULL,
    amount INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample data (optional)
INSERT INTO bicycle_rentals (start_time, end_time, total_hours, amount) VALUES
(8, 10, 2, 2000),
(14, 17, 3, 4500),
(22, 23, 1, 500);
