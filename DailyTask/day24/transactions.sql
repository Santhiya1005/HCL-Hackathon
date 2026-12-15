-- TASK 1: BEGIN TRANSACTION
BEGIN;

-- Insert a new enrollment
INSERT INTO enrollments
(enrollment_id, student_id, course_id, marks)
VALUES
(16, 10, 105, 90);

-- Create a savepoint
SAVEPOINT enrollment_savepoint;

-- Update student marks
UPDATE enrollments
SET marks = 95
WHERE enrollment_id = 16;

-- Check updated marks
SELECT * FROM enrollments
WHERE enrollment_id = 16;

-- Rollback to savepoint
ROLLBACK TO SAVEPOINT enrollment_savepoint;

-- Verify marks after rollback
SELECT * FROM enrollments
WHERE enrollment_id = 16;

-- Commit transaction
COMMIT;


-- TASK 2: COMPLETE ROLLBACK

BEGIN;

-- Insert another enrollment
INSERT INTO enrollments
(enrollment_id, student_id, course_id, marks)
VALUES
(17, 8, 105, 85);

-- Verify inserted record inside transaction
SELECT * FROM enrollments
WHERE enrollment_id = 17;

-- Rollback the entire transaction
ROLLBACK;

-- Verify that the record does not exist
SELECT * FROM enrollments
WHERE enrollment_id = 17;


-- TASK 3: VERIFY COMMITTED DATA

SELECT *
FROM enrollments
WHERE enrollment_id = 16;


-- Verify total enrollment count
SELECT COUNT(*) AS total_enrollments
FROM enrollments;
