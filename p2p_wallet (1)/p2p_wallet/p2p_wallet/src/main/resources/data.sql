-- Create table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    full_name VARCHAR(100),
    password VARCHAR(100)
);

-- Insert initial data
INSERT INTO users (username, full_name, password)
VALUES
    ('alice', 'Alice Johnson', 'password123'),
    ('bob', 'Bob Smith', 'password456');
