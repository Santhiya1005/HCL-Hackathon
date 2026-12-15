
-- Insert 10 Students
INSERT INTO students (student_id, student_name, department, semester)
VALUES
(1, 'Arun', 'CSE', 5),
(2, 'Priya', 'AIDS', 5),
(3, 'Karthik', 'ECE', 5),
(4, 'Divya', 'CSE', 5),
(5, 'Rahul', 'AIDS', 5),
(6, 'Sneha', 'ECE', 5),
(7, 'Vijay', 'CSE', 5),
(8, 'Meena', 'AIDS', 5),
(9, 'Ajay', 'ECE', 5),
(10, 'Nisha', 'CSE', 5);


-- Insert 5 Courses
INSERT INTO courses (course_id, course_name, credits)
VALUES
(101, 'Java Programming', 4),
(102, 'Database Management', 3),
(103, 'Data Structures', 4),
(104, 'Machine Learning', 3),
(105, 'Computer Networks', 3);


-- Insert 15 Enrollment Records
INSERT INTO enrollments (enrollment_id, student_id, course_id, marks)
VALUES
(1, 1, 101, 85),
(2, 1, 102, 78),
(3, 2, 101, 92),
(4, 2, 104, 88),
(5, 3, 103, 68),
(6, 3, 105, 74),
(7, 4, 101, 78),
(8, 4, 102, 82),
(9, 5, 104, 88),
(10, 5, 103, 91),
(11, 6, 105, 74),
(12, 7, 101, 95),
(13, 8, 104, 72),
(14, 9, 103, 81),
(15, 10, 102, 89);
