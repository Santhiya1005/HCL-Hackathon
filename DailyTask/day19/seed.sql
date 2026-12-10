USE employee_management;

-- 1. Insert Departments
INSERT INTO departments (department_name, location)
VALUES
('IT', 'Chennai'),
('HR', 'Coimbatore'),
('Finance', 'Bangalore'),
('Marketing', 'Hyderabad'),
('Sales', 'Erode');


-- 2. Insert Employees
INSERT INTO employees
(employee_name, email, phone, salary, job_role, joining_date, is_active, department_id)
VALUES
('Arun Kumar', 'arun@gmail.com', '9876543210', 55000.00, 'Software Engineer', '2023-01-15', TRUE, 1),
('Anitha Raj', 'anitha@gmail.com', '9876543211', 45000.00, 'HR Executive', '2022-06-10', TRUE, 2),
('Bala Krishnan', 'bala@gmail.com', '9876543212', 65000.00, 'Data Analyst', '2021-03-20', TRUE, 1),
('Divya S', 'divya@gmail.com', '9876543213', 35000.00, 'Accountant', '2024-02-12', TRUE, 3),
('Arun Prakash', 'arunprakash@gmail.com', '9876543214', 75000.00, 'Senior Developer', '2020-08-25', TRUE, 1),

('Karthik M', 'karthik@gmail.com', '9876543215', 40000.00, 'Marketing Executive', '2023-05-18', TRUE, 4),
('Priya R', 'priya@gmail.com', '9876543216', 60000.00, 'Sales Manager', '2021-11-30', TRUE, 5),
('Santhosh K', 'santhosh@gmail.com', '9876543217', 30000.00, 'Junior Developer', '2024-07-01', TRUE, 1),
('Anand S', 'anand@gmail.com', '9876543218', 52000.00, 'Financial Analyst', '2022-09-14', TRUE, 3),
('Meena Devi', 'meena@gmail.com', '9876543219', 48000.00, 'HR Manager', '2020-04-22', TRUE, 2),

('Ramesh P', 'ramesh@gmail.com', '9876543220', 28000.00, 'Sales Executive', '2024-01-10', TRUE, 5),
('Aakash V', 'aakash@gmail.com', '9876543221', 85000.00, 'Tech Lead', '2019-12-05', TRUE, 1),
('Nisha K', 'nisha@gmail.com', '9876543222', 32000.00, 'Marketing Analyst', '2023-08-19', TRUE, 4),
('Vijay Kumar', 'vijay@gmail.com', '9876543223', 70000.00, 'Finance Manager', '2021-02-28', TRUE, 3),
('Abinaya S', 'abinaya@gmail.com', '9876543224', 42000.00, 'HR Executive', '2024-03-15', TRUE, 2),

('Manoj R', 'manoj@gmail.com', '9876543225', 58000.00, 'Backend Developer', '2022-12-01', TRUE, 1),
('Deepa M', 'deepa@gmail.com', '9876543226', 38000.00, 'Accountant', '2023-06-25', TRUE, 3),
('Ajay Kumar', 'ajay@gmail.com', '9876543227', 62000.00, 'Sales Manager', '2020-10-11', TRUE, 5),
('Keerthana P', 'keerthana@gmail.com', '9876543228', 25000.00, 'Marketing Assistant', '2024-09-05', TRUE, 4),
('Rahul S', 'rahul@gmail.com', '9876543229', 90000.00, 'Software Architect', '2018-05-17', TRUE, 1),

('Akash Raj', NULL, '9876543230', 33000.00, 'Junior Analyst', '2023-11-20', TRUE, 3),
('Sneha R', 'sneha@gmail.com', '9876543231', 47000.00, 'HR Executive', '2022-07-08', TRUE, 2),
('Gokul M', NULL, '9876543232', 29000.00, 'Sales Executive', '2024-05-12', TRUE, 5),
('Pavithra S', 'pavithra@gmail.com', '9876543233', 53000.00, 'Data Scientist', '2021-09-23', TRUE, 1),
('Aravind K', 'aravind@gmail.com', '9876543234', 36000.00, 'Marketing Executive', '2023-04-16', TRUE, 4),

('Mohan Raj', 'mohan@gmail.com', '9876543235', 68000.00, 'Finance Analyst', '2020-01-30', TRUE, 3),
('Yamini D', 'yamini@gmail.com', '9876543236', 41000.00, 'HR Specialist', '2022-03-09', TRUE, 2),
('Surya P', 'surya@gmail.com', '9876543237', 76000.00, 'Full Stack Developer', '2021-06-21', TRUE, 1),
('Lavanya R', 'lavanya@gmail.com', '9876543238', 31000.00, 'Sales Executive', '2024-08-14', FALSE, 5),
('Naveen S', 'naveen@gmail.com', '9876543239', 44000.00, 'Marketing Manager', '2022-10-27', TRUE, 4);


-- 3. Verify Department Records
SELECT * FROM departments;

-- 4. Verify Employee Records
SELECT * FROM employees;

-- 5. Count Total Records
SELECT COUNT(*) AS total_employees FROM employees;

SELECT COUNT(*) AS total_departments FROM departments;
