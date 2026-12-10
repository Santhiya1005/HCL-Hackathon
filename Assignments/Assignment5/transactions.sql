
USE student_course_db;

-- TASK 1: Check initial enrollment records

SELECT * FROM enrollments;


-- TASK 2: Successful Transaction using COMMIT
-- Enroll student 6 in Data Structures

START TRANSACTION;

INSERT INTO enrollments
(student_id, course_id, enrollment_date, grade)
VALUES
(6, 105, '2026-02-01', 88);

COMMIT;

-- Verify committed record

SELECT *
FROM enrollments
WHERE student_id = 6
AND course_id = 105;


-- TASK 3: Failed Transaction using ROLLBACK
-- Try enrolling student 7 in an invalid course

START TRANSACTION;

INSERT INTO enrollments
(student_id, course_id, enrollment_date, grade)
VALUES
(7, 999, '2026-02-02', 90);

-- The INSERT fails because course 999 does not exist.
-- Roll back the transaction.

ROLLBACK;

-- Verify that no invalid enrollment exists

SELECT *
FROM enrollments
WHERE course_id = 999;


-- TASK 4: Verify Final Enrollment Count

SELECT COUNT(*) AS total_enrollments
FROM enrollments;
