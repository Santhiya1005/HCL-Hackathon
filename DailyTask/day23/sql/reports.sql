
-- Task 6: Student-Course Report using INNER JOIN

SELECT
    s.student_name,
    c.course_name,
    s.department,
    e.marks
FROM students s
INNER JOIN enrollments e
    ON s.student_id = e.student_id
INNER JOIN courses c
    ON e.course_id = c.course_id
ORDER BY s.student_name;


-- Task 7: Department-wise Average and Student Count

SELECT
    s.department,
    COUNT(DISTINCT s.student_id) AS total_students,
    ROUND(AVG(e.marks), 2) AS average_marks
FROM students s
INNER JOIN enrollments e
    ON s.student_id = e.student_id
GROUP BY s.department
ORDER BY s.department;


-- Task 8: High-performing Courses
-- Display courses with average marks greater than 75

SELECT
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments,
    ROUND(AVG(e.marks), 2) AS average_marks
FROM courses c
INNER JOIN enrollments e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING AVG(e.marks) > 75
ORDER BY average_marks DESC;
