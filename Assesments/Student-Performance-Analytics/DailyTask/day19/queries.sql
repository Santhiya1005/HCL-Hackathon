USE employee_management;

-- 1. CREATE: Create a temporary table
CREATE TABLE employee_backup (
    backup_id INT AUTO_INCREMENT PRIMARY KEY,
    employee_name VARCHAR(100),
    salary DECIMAL(10,2)
);

-- 2. INSERT: Insert a record into backup table
INSERT INTO employee_backup (employee_name, salary)
VALUES ('Test Employee', 30000.00);

-- 3. SELECT: Display all employees
SELECT * FROM employees;

-- 4. UPDATE: Update an employee salary
UPDATE employees
SET salary = 60000.00
WHERE employee_id = 1;

-- 5. DELETE: Delete a specific backup record
DELETE FROM employee_backup
WHERE backup_id = 1;

-- Q1. Display employees earning more than 40000
SELECT *
FROM employees
WHERE salary > 40000;


-- Q2. Find employees whose salary is between 30000 and 60000
SELECT *
FROM employees
WHERE salary BETWEEN 30000 AND 60000;

-- Q3. Find employees whose names start with 'A'
SELECT *
FROM employees
WHERE employee_name LIKE 'A%';

-- Q4. Find employees belonging to departments 1, 2, or 3
SELECT *
FROM employees
WHERE department_id IN (1, 2, 3);

-- Q5. Display employees hired after 2024-01-01
SELECT *
FROM employees
WHERE joining_date > '2024-01-01';

-- Q6. Find employees whose names contain 'an'
SELECT *
FROM employees
WHERE employee_name LIKE '%an%';

-- Q7. Display employees in descending order of salary
SELECT *
FROM employees
ORDER BY salary DESC;


-- Q8. Find the top 5 highest-paid employees
SELECT *
FROM employees
ORDER BY salary DESC
LIMIT 5;

-- Q9. Find employees whose email is NULL
SELECT *
FROM employees
WHERE email IS NULL;

-- Q10. Display employees earning less than 35000
SELECT *
FROM employees
WHERE salary < 35000;


-- Q11. Find employees hired between 2022 and 2024
SELECT *
FROM employees
WHERE joining_date BETWEEN '2022-01-01' AND '2024-12-31';

-- Q12. Count employees in each department
SELECT
    d.department_name,
    COUNT(e.employee_id) AS total_employees
FROM departments d
LEFT JOIN employees e
    ON d.department_id = e.department_id
GROUP BY d.department_id, d.department_name
ORDER BY total_employees DESC;

-- 1. Sort employees by salary (ascending)
SELECT *
FROM employees
ORDER BY salary ASC;


-- 2. Sort employees by joining date
SELECT *
FROM employees
ORDER BY joining_date ASC;


-- 3. Display employees department-wise
SELECT
    e.employee_name,
    e.job_role,
    d.department_name
FROM employees e
INNER JOIN departments d
    ON e.department_id = d.department_id
ORDER BY d.department_name;


-- 4. Display active employees
SELECT *
FROM employees
WHERE is_active = TRUE;

-- Start transaction
START TRANSACTION;

-- Update salary for employee ID 2
UPDATE employees
SET salary = salary + 5000
WHERE employee_id = 2;

-- Verify updated record
SELECT *
FROM employees
WHERE employee_id = 2;

-- Save changes
COMMIT;

START TRANSACTION;

-- Temporarily update salary
UPDATE employees
SET salary = salary + 10000
WHERE employee_id = 3;

-- Verify temporary change
SELECT *
FROM employees
WHERE employee_id = 3;

-- Undo the change
ROLLBACK;

-- Verify original salary is restored
SELECT *
FROM employees
WHERE employee_id = 3;

START TRANSACTION;

-- Delete a specific employee
DELETE FROM employees
WHERE employee_id = 30;

-- Verify deletion
SELECT *
FROM employees
WHERE employee_id = 30;

-- Undo deletion for practice
ROLLBACK;

-- Verify employee is restored
SELECT *
FROM employees
WHERE employee_id = 30;


-- ==========================================
-- SECTION 11: CLEANUP
-- ==========================================

-- Remove practice backup table
DROP TABLE IF EXISTS employee_backup;
