-- Create a view for student enrollment and payment details
CREATE OR REPLACE VIEW Enrollment_Payment_View AS
SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
INNER JOIN Course c ON e.course_id = c.course_id
LEFT JOIN Payment p ON e.enrollment_id = p.enrollment_id;

-- Display the view
SELECT * FROM Enrollment_Payment_View;

-- Create an index for faster student enrollment searches
CREATE INDEX idx_enrollment_student_id
ON Enrollment(student_id);
