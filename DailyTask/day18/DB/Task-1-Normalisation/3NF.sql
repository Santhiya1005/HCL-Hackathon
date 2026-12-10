CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    student_email VARCHAR(100) UNIQUE NOT NULL
);

INSERT INTO students VALUES
(101,'Arun','arun@gmail.com'),
(102,'Bala','bala@gmail.com'),
(103,'Charan','charan@gmail.com'),
(104,'Deepa','deepa@gmail.com'),
(105,'Ezhil','ezhil@gmail.com');

CREATE TABLE faculty (
    faculty_id INT PRIMARY KEY,
    faculty_name VARCHAR(100) NOT NULL
);

INSERT INTO faculty VALUES
(301,'Kumar'),
(302,'Priya'),
(303,'Divya');

CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    faculty_id INT NOT NULL REFERENCES faculty(faculty_id),
    course_fee DECIMAL(10,2) NOT NULL
);

INSERT INTO courses VALUES
(201,'Java',301,5000),
(202,'Python',302,4500),
(203,'SQL',303,3500);

CREATE TABLE registrations (
    student_id INT REFERENCES students(student_id),
    course_id INT REFERENCES courses(course_id),
    registration_date DATE NOT NULL,
    PRIMARY KEY(student_id, course_id)
);

INSERT INTO registrations VALUES
(101,201,'2026-12-01'),
(101,202,'2026-12-01'),
(102,201,'2026-12-02'),
(103,203,'2026-12-02'),
(103,202,'2026-12-03'),
(104,203,'2026-12-03'),
(105,201,'2026-12-04'),
(105,202,'2026-12-04'),
(102,203,'2026-12-05');

-- Display final registration details
SELECT s.student_id, s.student_name, s.student_email,
       c.course_name, f.faculty_name, c.course_fee,
       r.registration_date
FROM registrations r
JOIN students s ON r.student_id = s.student_id
JOIN courses c ON r.course_id = c.course_id
JOIN faculty f ON c.faculty_id = f.faculty_id
ORDER BY s.student_id;

-- Display table records
SELECT * FROM students;
SELECT * FROM faculty;
SELECT * FROM courses;
SELECT * FROM registrations;
