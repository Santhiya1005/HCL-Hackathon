CREATE TABLE students_2nf (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    student_email VARCHAR(100)
);

INSERT INTO students_2nf VALUES
(101,'Arun','arun@gmail.com'),
(102,'Bala','bala@gmail.com'),
(103,'Charan','charan@gmail.com'),
(104,'Deepa','deepa@gmail.com'),
(105,'Ezhil','ezhil@gmail.com');

CREATE TABLE courses_2nf (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100),
    faculty_id INT,
    faculty_name VARCHAR(100),
    course_fee DECIMAL(10,2)
);

INSERT INTO courses_2nf VALUES
(201,'Java',301,'Kumar',5000),
(202,'Python',302,'Priya',4500),
(203,'SQL',303,'Divya',3500);

CREATE TABLE registrations_2nf (
    student_id INT,
    course_id INT,
    registration_date DATE,
    PRIMARY KEY(student_id, course_id),
    FOREIGN KEY(student_id) REFERENCES students_2nf(student_id),
    FOREIGN KEY(course_id) REFERENCES courses_2nf(course_id)
);

INSERT INTO registrations_2nf VALUES
(101,201,'2026-12-01'),
(101,202,'2026-12-01'),
(102,201,'2026-12-02'),
(103,203,'2026-12-02'),
(103,202,'2026-12-03'),
(104,203,'2026-12-03'),
(105,201,'2026-12-04'),
(105,202,'2026-12-04'),
(102,203,'2026-12-05');

SELECT * FROM students_2nf;
SELECT * FROM courses_2nf;
SELECT * FROM registrations_2nf;
