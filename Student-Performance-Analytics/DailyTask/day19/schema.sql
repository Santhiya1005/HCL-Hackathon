-- 1. Create Database
CREATE DATABASE IF NOT EXISTS employee_management;

-- Select Database
USE employee_management;

-- 2. Create Departments Table
CREATE TABLE departments (
    department_id INT AUTO_INCREMENT PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL UNIQUE,
    location VARCHAR(100) NOT NULL
);

-- 3. Create Employees Table
CREATE TABLE employees (
    employee_id INT AUTO_INCREMENT PRIMARY KEY,
    employee_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE,
    phone VARCHAR(15),
    salary DECIMAL(10,2) NOT NULL,
    job_role VARCHAR(100) NOT NULL,
    joining_date DATE NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    department_id INT,

    -- Foreign Key Constraint
    CONSTRAINT fk_employee_department
        FOREIGN KEY (department_id)
        REFERENCES departments(department_id),

    -- Salary Validation
    CONSTRAINT chk_employee_salary
        CHECK (salary >= 0)
);

-- 4. Verify Tables
SHOW TABLES;

-- 5. Describe Table Structures
DESCRIBE departments;
DESCRIBE employees;
