
USE student_course_db;

-- Insert Students
INSERT INTO students
(student_id, student_name, email, department, age)
VALUES
(1, 'Arun', 'arun@gmail.com', 'CSE', 21),
(2, 'Bala', 'bala@gmail.com', 'AIDS', 20),
(3, 'Charan', 'charan@gmail.com', 'IT', 22),
(4, 'Deepa', 'deepa@gmail.com', 'ECE', 21),
(5, 'Ezhil', 'ezhil@gmail.com', 'CSE', 20),
(6, 'Farah', 'farah@gmail.com', 'AIDS', 22),
(7, 'Gokul', 'gokul@gmail.com', 'IT', 21),
(8, 'Hari', 'hari@gmail.com', 'ECE', 23),
(9, 'Indhu', 'indhu@gmail.com', 'CSE', 20),
(10, 'Jeeva', 'jeeva@gmail.com', 'AIDS', 21);


-- Insert Courses
INSERT INTO courses
(course_id, course_name, instructor, course_fee)
VALUES
(101, 'Java Programming', 'Ramesh', 5000.00),
(102, 'Database Management', 'Suresh', 4500.00),
(103, 'Python Programming', 'Kumar', 4000.00),
(104, 'Web Development', 'Priya', 5500.00),
(105, 'Data Structures', 'Anitha', 6000.00);


-- Insert Enrollments
INSERT INTO enrollments
(student_id, course_id, enrollment_date, grade)
VALUES
(1, 101, '2026-01-10', 85),
(2, 102, '2026-01-11', 90),
(3, 103, '2026-01-12', 78),
(4, 104, '2026-01-13', 88),
(5, 105, '2026-01-14', 92),
(6, 101, '2026-01-15', 75),
(7, 102, '2026-01-16', 82),
(8, 103, '2026-01-17', 95),
(9, 104, '2026-01-18', 80),
(10, 105, '2026-01-19', 87),
(1, 102, '2026-01-20', 91),
(2, 103, '2026-01-21', 84),
(3, 104, '2026-01-22', 89),
(4, 105, '2026-01-23', 76),
(5, 101, '2026-01-24', 93);


-- Verify Students
SELECT * FROM students;

-- Verify Courses
SELECT * FROM courses;

-- Verify Enrollments
SELECT * FROM enrollments;
