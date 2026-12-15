-- Insert 10 Students
INSERT INTO students
(student_id, student_name, email, department, semester, admission_date)
VALUES
(1, 'Arun', 'arun@gmail.com', 'CSE', 5, '2024-07-10'),
(2, 'Priya', 'priya@gmail.com', 'AIDS', 5, '2024-07-10'),
(3, 'Karthik', 'karthik@gmail.com', 'ECE', 5, '2024-07-12'),
(4, 'Divya', 'divya@gmail.com', 'CSE', 5, '2024-07-12'),
(5, 'Rahul', 'rahul@gmail.com', 'AIDS', 5, '2024-07-15'),
(6, 'Sneha', 'sneha@gmail.com', 'ECE', 5, '2024-07-15'),
(7, 'Vijay', 'vijay@gmail.com', 'CSE', 5, '2024-07-18'),
(8, 'Meena', 'meena@gmail.com', 'AIDS', 5, '2024-07-18'),
(9, 'Ajay', 'ajay@gmail.com', 'ECE', 5, '2024-07-20'),
(10, 'Nisha', 'nisha@gmail.com', 'CSE', 5, '2024-07-20');


-- Insert 5 Courses
INSERT INTO courses
(course_id, course_name, credits, department)
VALUES
(101, 'Java Programming', 4, 'CSE'),
(102, 'Database Management', 3, 'CSE'),
(103, 'Data Structures', 4, 'CSE'),
(104, 'Machine Learning', 3, 'AIDS'),
(105, 'Computer Networks', 3, 'ECE');


-- Insert 15 Enrollments
INSERT INTO enrollments
(enrollment_id, student_id, course_id, marks, enrollment_date)
VALUES
(1, 1, 101, 85, '2025-01-10'),
(2, 1, 102, 78, '2025-01-10'),
(3, 2, 101, 92, '2025-01-11'),
(4, 2, 104, 88, '2025-01-11'),
(5, 3, 103, 68, '2025-01-12'),
(6, 3, 105, 74, '2025-01-12'),
(7, 4, 101, 78, '2025-01-13'),
(8, 4, 102, 82, '2025-01-13'),
(9, 5, 104, 88, '2025-01-14'),
(10, 5, 103, 91, '2025-01-14'),
(11, 6, 105, 74, '2025-01-15'),
(12, 7, 101, 95, '2025-01-16'),
(13, 8, 104, 72, '2025-01-17'),
(14, 9, 103, 81, '2025-01-18'),
(15, 10, 102, 89, '2025-01-19');
