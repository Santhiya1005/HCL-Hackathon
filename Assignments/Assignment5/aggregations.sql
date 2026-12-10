
USE student_course_db;

-- TASK 1: Count total enrollments per course

SELECT
    c.course_name,
    COUNT(e.enrollment_id) AS total_students
FROM courses c
LEFT JOIN enrollments e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;


-- TASK 2: Calculate average grade per course

SELECT
    c.course_name,
    AVG(e.grade) AS average_grade
FROM courses c
INNER JOIN enrollments e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;


-- TASK 3: Courses having more than 2 enrollments

SELECT
    c.course_name,
    COUNT(e.enrollment_id) AS total_students
FROM courses c
INNER JOIN enrollments e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 2;


-- TASK 4: Courses with average grade above 85

SELECT
    c.course_name,
    AVG(e.grade) AS average_grade
FROM courses c
INNER JOIN enrollments e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING AVG(e.grade) > 85;


-- TASK 5: Complete Course-wise Report

SELECT
    c.course_name,
    COUNT(e.enrollment_id) AS total_students,
    ROUND(AVG(e.grade), 2) AS average_grade,
    MAX(e.grade) AS highest_grade,
    MIN(e.grade) AS lowest_grade
FROM courses c
LEFT JOIN enrollments e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY average_grade DESC;
