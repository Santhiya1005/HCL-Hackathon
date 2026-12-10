
USE student_course_db;

-- TASK 1: INNER JOIN
-- Display students who enrolled in courses

SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_date,
    e.grade
FROM students s
INNER JOIN enrollments e
    ON s.student_id = e.student_id
INNER JOIN courses c
    ON e.course_id = c.course_id;


-- TASK 2: LEFT JOIN
-- Display all students, including those
-- who have not enrolled in any course

SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.grade
FROM students s
LEFT JOIN enrollments e
    ON s.student_id = e.student_id
LEFT JOIN courses c
    ON e.course_id = c.course_id;


-- TASK 3: INNER JOIN
-- Display students enrolled in Java Programming

SELECT
    s.student_name,
    c.course_name,
    e.grade
FROM students s
INNER JOIN enrollments e
    ON s.student_id = e.student_id
INNER JOIN courses c
    ON e.course_id = c.course_id
WHERE c.course_name = 'Java Programming';


-- TASK 4: LEFT JOIN
-- Find students who have not enrolled in any course

SELECT
    s.student_id,
    s.student_name
FROM students s
LEFT JOIN enrollments e
    ON s.student_id = e.student_id
WHERE e.enrollment_id IS NULL;


-- TASK 5: INNER JOIN
-- Display course-wise student details

SELECT
    c.course_name,
    s.student_name,
    e.grade
FROM courses c
INNER JOIN enrollments e
    ON c.course_id = e.course_id
INNER JOIN students s
    ON e.student_id = s.student_id
ORDER BY c.course_name;
