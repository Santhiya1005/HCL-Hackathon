
USE student_course_db;

-- TASK 1: WHERE
-- Display students from CSE department

SELECT *
FROM students
WHERE department = 'CSE';


-- TASK 2: IN
-- Display students from CSE and AIDS departments

SELECT *
FROM students
WHERE department IN ('CSE', 'AIDS');


-- TASK 3: BETWEEN
-- Display students whose age is between 20 and 22

SELECT *
FROM students
WHERE age BETWEEN 20 AND 22;


-- TASK 4: LIKE
-- Display students whose names start with 'A'

SELECT *
FROM students
WHERE student_name LIKE 'A%';


-- TASK 5: LIKE
-- Display students whose names end with 'a'

SELECT *
FROM students
WHERE student_name LIKE '%a';


-- TASK 6: WHERE with multiple conditions

SELECT *
FROM students
WHERE department = 'CSE'
AND age > 20;


-- TASK 7: BETWEEN on course fees

SELECT *
FROM courses
WHERE course_fee BETWEEN 4000 AND 5500;


-- TASK 8: IN on course names

SELECT *
FROM courses
WHERE course_name IN (
    'Java Programming',
    'Python Programming'
);
