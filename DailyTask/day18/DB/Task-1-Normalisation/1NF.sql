CREATE TABLE registrations_1nf (
    student_id INT,
    student_name VARCHAR(100),
    student_email VARCHAR(100),
    course_id INT,
    course_name VARCHAR(100),
    faculty_id INT,
    faculty_name VARCHAR(100),
    course_fee DECIMAL(10,2),
    registration_date DATE,
    PRIMARY KEY (student_id, course_id)
);

INSERT INTO registrations_1nf VALUES
(101,'Arun','arun@gmail.com',201,'Java',301,'Kumar',5000,'2026-12-01'),
(101,'Arun','arun@gmail.com',202,'Python',302,'Priya',4500,'2026-12-01'),
(102,'Bala','bala@gmail.com',201,'Java',301,'Kumar',5000,'2026-12-02'),
(103,'Charan','charan@gmail.com',203,'SQL',303,'Divya',3500,'2026-12-02'),
(103,'Charan','charan@gmail.com',202,'Python',302,'Priya',4500,'2026-12-03'),
(104,'Deepa','deepa@gmail.com',203,'SQL',303,'Divya',3500,'2026-12-03'),
(105,'Ezhil','ezhil@gmail.com',201,'Java',301,'Kumar',5000,'2026-12-04'),
(105,'Ezhil','ezhil@gmail.com',202,'Python',302,'Priya',4500,'2026-12-04'),
(102,'Bala','bala@gmail.com',203,'SQL',303,'Divya',3500,'2026-12-05');

SELECT * FROM registrations_1nf;
