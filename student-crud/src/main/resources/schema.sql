-- ============================================================
-- SQL Setup Script for Student CRUD Application
-- Run this script in PostgreSQL before starting the application
-- ============================================================

-- Step 1: Create the database (run as superuser if needed)
-- CREATE DATABASE studentdb;

-- Step 2: Connect to the database
-- \c studentdb

-- Step 3: Create the students table
CREATE TABLE IF NOT EXISTS students (
    id      SERIAL PRIMARY KEY,         -- Auto-incrementing primary key
    name    VARCHAR(100) NOT NULL,      -- Student full name
    email   VARCHAR(150) NOT NULL UNIQUE, -- Unique email address
    course  VARCHAR(100) NOT NULL       -- Enrolled course name
);

-- Step 4: (Optional) Insert sample data for testing
INSERT INTO students (name, email, course) VALUES
    ('Alice Johnson', 'alice@example.com', 'Computer Science'),
    ('Bob Smith',     'bob@example.com',   'Data Science'),
    ('Carol White',   'carol@example.com', 'Cybersecurity');
