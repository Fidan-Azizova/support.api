CREATE DATABASE IF NOT EXISTS support_db;
USE support_db;

CREATE TABLE IF NOT EXISTS contact_messages (
    id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone_country_code VARCHAR(10) NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    message TEXT NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    created_at DATETIME NOT NULL
);

-- FAQ cədvəli (BE-009-da varsa bunu yaratma)
CREATE TABLE IF NOT EXISTS faqs (
    id INT PRIMARY KEY AUTO_INCREMENT,
    question TEXT NOT NULL,
    answer TEXT NOT NULL,
    order_number INT NOT NULL
);

-- Test datası: contact_messages (3 qeyd)
INSERT INTO contact_messages (first_name, last_name, email, phone_country_code, phone_number, message, is_read, created_at) VALUES
('Aysel', 'Mammadova', 'aysel.mammadova@example.com', '+994', '501234567', 'Hello, I cannot log in to my account since yesterday.', FALSE, NOW()),
('Rahul', 'Sharma', 'rahul.sharma@example.com', '+91', '9876543210', 'I would like to know how to cancel my subscription plan.', FALSE, NOW()),
('John', 'Smith', 'john.smith@example.com', '+1', '2025550143', 'The video keeps buffering on my phone, please help me fix it.', TRUE, NOW());

-- Test datası: faqs
INSERT INTO faqs (question, answer, order_number) VALUES
('How do I create an account?', 'Click Sign Up and fill in the form.', 1),
('How can I reset my password?', 'Use the Forgot Password link on the login page.', 2),
('How do I cancel my subscription?', 'Go to Settings > Subscription and click Cancel.', 3);
