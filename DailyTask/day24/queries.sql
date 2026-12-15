-- Q1. Display all students
SELECT *
FROM students;


-- Q2. Find students belonging to CSE department
SELECT student_id, student_name, department
FROM students
WHERE department = 'CSE';


-- Q3. Find students enrolled in Java Programming
SELECT s.student_name, c.course_name
FROM students s
INNER JOIN enrollments e
ON s.student_id = e.student_id
INNER JOIN courses c
ON e.course_id = c.course_id
WHERE c.course_name = 'Java Programming';


-- Q4. Find students whose marks are between 70 and 90
SELECT s.student_name, c.course_name, e.marks
FROM students s
INNER JOIN enrollments e
ON s.student_id = e.student_id
INNER JOIN courses c
ON e.course_id = c.course_id
WHERE e.marks BETWEEN 70 AND 90;


-- Q5. Display student names, course names and marks
SELECT s.student_name, c.course_name, e.marks
FROM students s
INNER JOIN enrollments e
ON s.student_id = e.student_id
INNER JOIN courses c
ON e.course_id = c.course_id
ORDER BY s.student_name;


-- Q6. Display all students including those without enrollment
SELECT s.student_id, s.student_name, c.course_name
FROM students s
LEFT JOIN enrollments e
ON s.student_id = e.student_id
LEFT JOIN courses c
ON e.course_id = c.course_id
ORDER BY s.student_id;


-- Q7. Display department-wise student count
SELECT department, COUNT(*) AS total_students
FROM students
GROUP BY department
ORDER BY department;


-- Q8. Find course-wise average marks
SELECT c.course_name,
       COUNT(e.enrollment_id) AS total_enrollments,
       ROUND(AVG(e.marks), 2) AS average_marks
FROM courses c
INNER JOIN enrollments e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY average_marks DESC;


-- Q9. Find courses with average marks greater than 75
SELECT c.course_name,
       ROUND(AVG(e.marks), 2) AS average_marks
FROM courses c
INNER JOIN enrollments e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING AVG(e.marks) > 75;


-- Q10. Find departments having more than 2 students
SELECT department, COUNT(*) AS total_students
FROM students
GROUP BY department
HAVING COUNT(*) > 2;


-- =========================================
-- ADVANCED SQL: SUBQUERIES
-- =========================================

-- Find students scoring above overall average marks
SELECT DISTINCT s.student_id, s.student_name
FROM students s
INNER JOIN enrollments e
ON s.student_id = e.student_id
WHERE e.marks > (
    SELECT AVG(marks)
    FROM enrollments
);


-- Find the student with the highest marks
SELECT s.student_name, e.marks
FROM students s
INNER JOIN enrollments e
ON s.student_id = e.student_id
WHERE e.marks = (
    SELECT MAX(marks)
    FROM enrollments
);


-- Find courses having more enrollments than average
-- enrollment count per course, including courses with zero enrollments
SELECT c.course_name, COUNT(e.enrollment_id) AS total_enrollments
FROM courses c
LEFT JOIN enrollments e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > (
    SELECT AVG(course_count)
    FROM (
        SELECT COUNT(e2.enrollment_id) AS course_count
        FROM courses c2
        LEFT JOIN enrollments e2
        ON c2.course_id = e2.course_id
        GROUP BY c2.course_id
    ) AS course_totals
);
