-- 1. Students belonging to a particular department
SELECT * FROM Student
WHERE department = 'CSE';

-- 2. Courses with fees between 5000 and 20000
SELECT * FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;

-- 3. Students enrolled in multiple courses
SELECT s.student_id, s.student_name, COUNT(e.course_id) AS total_courses
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(e.course_id) > 1;

-- 4. Display all students, including those without enrollment
SELECT s.student_id, s.student_name, e.enrollment_id
FROM Student s
LEFT JOIN Enrollment e ON s.student_id = e.student_id;

-- 5. Course-wise enrollment report
SELECT c.course_name, COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;

-- 6. Courses having more than three enrollments
SELECT c.course_name, COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
INNER JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;

-- 7. Total revenue from successful payments
SELECT SUM(amount) AS total_revenue
FROM Payment
WHERE payment_status = 'Paid';

-- 8. Students enrolled but payment not completed
SELECT s.student_name, c.course_name, p.payment_status
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
INNER JOIN Course c ON e.course_id = c.course_id
LEFT JOIN Payment p ON e.enrollment_id = p.enrollment_id
WHERE p.payment_id IS NULL OR p.payment_status <> 'Paid';
