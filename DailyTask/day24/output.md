
PS C:\day-24-assessment-2-sql> psql -U postgres

Password for user postgres:

psql (17.0)
Type "help" for help.

postgres=# CREATE DATABASE day24_db;
CREATE DATABASE

postgres=# \c day24_db
You are now connected to database "day24_db" as user "postgres".

day24_db=# \i schema.sql
CREATE TABLE
CREATE TABLE
CREATE TABLE

day24_db=# \i seed.sql
INSERT 0 10
INSERT 0 5
INSERT 0 15

day24_db=# SELECT COUNT(*) FROM students;
 count
-------
    10
(1 row)

day24_db=# SELECT COUNT(*) FROM courses;
 count
-------
     5
(1 row)

day24_db=# SELECT COUNT(*) FROM enrollments;
 count
-------
    15
(1 row)

day24_db=# SELECT department, COUNT(*) AS total_students
day24_db-# FROM students
day24_db-# GROUP BY department
day24_db-# ORDER BY department;

 department | total_students
------------+---------------
 AIDS       |             3
 CSE        |             4
 ECE        |             3
(3 rows)

day24_db=# SELECT c.course_name,
day24_db-#        ROUND(AVG(e.marks), 2) AS average_marks
day24_db-# FROM courses c
day24_db-# JOIN enrollments e ON c.course_id = e.course_id
day24_db-# GROUP BY c.course_id, c.course_name
day24_db-# ORDER BY average_marks DESC;

      course_name       | average_marks
------------------------+--------------
 Java Programming       |        87.50
 Database Management    |        83.00
 Machine Learning       |        82.67
 Data Structures        |        80.00
 Computer Networks      |        74.00
(5 rows)

day24_db=# \i transactions.sql
BEGIN
INSERT 0 1
SAVEPOINT
UPDATE 1
ROLLBACK
COMMIT
BEGIN
INSERT 0 1
ROLLBACK

day24_db=# SELECT COUNT(*) FROM enrollments;
 count
-------
    16
(1 row)

day24_db=# \q

PS C:\day-24-assessment-2-sql>
