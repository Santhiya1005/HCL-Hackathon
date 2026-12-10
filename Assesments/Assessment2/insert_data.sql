INSERT INTO Student VALUES
(1, 'Arun Kumar', 'CSE', 'arun@gmail.com', '2024-06-10'),
(2, 'Priya Sharma', 'IT', 'priya@gmail.com', '2024-06-12'),
(3, 'Karthik Raj', 'ECE', 'karthik@gmail.com', '2024-06-15'),
(4, 'Divya S', 'CSE', 'divya@gmail.com', '2024-06-18'),
(5, 'Rahul M', 'IT', 'rahul@gmail.com', '2024-06-20'),
(6, 'Sneha R', 'AIML', 'sneha@gmail.com', '2024-06-22'),
(7, 'Vijay K', 'ECE', 'vijay@gmail.com', '2024-06-25'),
(8, 'Anitha P', 'CSE', 'anitha@gmail.com', '2024-06-28'),
(9, 'Manoj T', 'AIML', 'manoj@gmail.com', '2024-07-01'),
(10, 'Meena R', 'IT', 'meena@gmail.com', '2024-07-05');

INSERT INTO Course VALUES
(101, 'Java Programming', 'Programming', 8000),
(102, 'Database Management', 'Database', 6000),
(103, 'Python Development', 'Programming', 12000),
(104, 'Web Development', 'Development', 15000),
(105, 'Machine Learning', 'AI', 20000);

INSERT INTO Enrollment VALUES
(1, 1, 101, '2025-01-05', 'Completed'),
(2, 1, 102, '2025-01-08', 'Enrolled'),
(3, 2, 101, '2025-01-10', 'Completed'),
(4, 2, 103, '2025-01-12', 'Enrolled'),
(5, 3, 102, '2025-01-15', 'Completed'),
(6, 4, 101, '2025-01-18', 'Enrolled'),
(7, 4, 104, '2025-01-20', 'Enrolled'),
(8, 5, 103, '2025-01-22', 'Completed'),
(9, 5, 104, '2025-01-25', 'Enrolled'),
(10, 6, 105, '2025-02-01', 'Enrolled'),
(11, 7, 102, '2025-02-03', 'Completed'),
(12, 8, 101, '2025-02-05', 'Enrolled'),
(13, 9, 105, '2025-02-08', 'Enrolled'),
(14, 10, 103, '2025-02-10', 'Completed'),
(15, 3, 104, '2025-02-12', 'Enrolled');

INSERT INTO Payment VALUES
(1, 1, 8000, '2025-01-05', 'Paid'),
(2, 2, 6000, '2025-01-08', 'Pending'),
(3, 3, 8000, '2025-01-10', 'Paid'),
(4, 4, 12000, '2025-01-12', 'Failed'),
(5, 5, 6000, '2025-01-15', 'Paid'),
(6, 6, 8000, '2025-01-18', 'Pending'),
(7, 7, 15000, '2025-01-20', 'Paid'),
(8, 8, 12000, '2025-01-22', 'Paid'),
(9, 9, 15000, '2025-01-25', 'Pending'),
(10, 10, 20000, '2025-02-01', 'Paid'),
(11, 11, 6000, '2025-02-03', 'Paid'),
(12, 12, 8000, '2025-02-05', 'Failed'),
(13, 13, 20000, '2025-02-08', 'Pending'),
(14, 14, 12000, '2025-02-10', 'Paid'),
(15, 15, 15000, '2025-02-12', 'Pending');
