## 1. Java Execution

PS C:\Users\Santhiya\Desktop\day-23-ai-integration-modern-java\java> javac -d . Student.java StudentService.java Main.java

PS C:\Users\Santhiya\Desktop\day-23-ai-integration-modern-java\java> java javaassessment.Main

===== ALL STUDENTS =====
Student ID: 1, Name: Arun, Department: CSE, Semester: 5, Marks: 85.0, Attendance: 92.0%
Student ID: 2, Name: Priya, Department: AIDS, Semester: 5, Marks: 92.0, Attendance: 95.0%
Student ID: 3, Name: Karthik, Department: ECE, Semester: 5, Marks: 68.0, Attendance: 85.0%
Student ID: 4, Name: Divya, Department: CSE, Semester: 5, Marks: 78.0, Attendance: 90.0%
Student ID: 5, Name: Rahul, Department: AIDS, Semester: 5, Marks: 88.0, Attendance: 88.0%
Student ID: 6, Name: Sneha, Department: ECE, Semester: 5, Marks: 74.0, Attendance: 91.0%
Student ID: 7, Name: Vijay, Department: CSE, Semester: 5, Marks: 95.0, Attendance: 96.0%
Student ID: 8, Name: Meena, Department: AIDS, Semester: 5, Marks: 72.0, Attendance: 87.0%
Student ID: 9, Name: Ajay, Department: ECE, Semester: 5, Marks: 81.0, Attendance: 93.0%
Student ID: 10, Name: Nisha, Department: CSE, Semester: 5, Marks: 89.0, Attendance: 94.0%

===== STUDENTS ABOVE 75 MARKS =====
Student ID: 1, Name: Arun, Department: CSE, Semester: 5, Marks: 85.0, Attendance: 92.0%
Student ID: 2, Name: Priya, Department: AIDS, Semester: 5, Marks: 92.0, Attendance: 95.0%
Student ID: 4, Name: Divya, Department: CSE, Semester: 5, Marks: 78.0, Attendance: 90.0%
Student ID: 5, Name: Rahul, Department: AIDS, Semester: 5, Marks: 88.0, Attendance: 88.0%
Student ID: 7, Name: Vijay, Department: CSE, Semester: 5, Marks: 95.0, Attendance: 96.0%
Student ID: 9, Name: Ajay, Department: ECE, Semester: 5, Marks: 81.0, Attendance: 93.0%
Student ID: 10, Name: Nisha, Department: CSE, Semester: 5, Marks: 89.0, Attendance: 94.0%

===== DEPARTMENT-WISE AVERAGE =====
AIDS : 84.00
CSE : 86.75
ECE : 74.33

===== TOP 3 STUDENTS =====
Student ID: 7, Name: Vijay, Department: CSE, Semester: 5, Marks: 95.0, Attendance: 96.0%
Student ID: 2, Name: Priya, Department: AIDS, Semester: 5, Marks: 92.0, Attendance: 95.0%
Student ID: 10, Name: Nisha, Department: CSE, Semester: 5, Marks: 89.0, Attendance: 94.0%


## 2. PostgreSQL Execution

PS C:\Users\Santhiya\Desktop\day-23-ai-integration-modern-java> psql -U postgres -d day23_db

Password for user postgres:

day23_db=# \i 'C:/Users/Santhiya/Desktop/day-23-ai-integration-modern-java/sql/schema.sql'

CREATE TABLE
CREATE TABLE
CREATE TABLE

day23_db=# \i 'C:/Users/Santhiya/Desktop/day-23-ai-integration-modern-java/sql/seed.sql'

INSERT 0 10
INSERT 0 5
INSERT 0 15


## 3. Verify Record Counts

day23_db=# SELECT COUNT(*) FROM students;

 count
-------
    10
(1 row)

day23_db=# SELECT COUNT(*) FROM courses;

 count
-------
     5
(1 row)

day23_db=# SELECT COUNT(*) FROM enrollments;

 count
-------
    15
(1 row)


## 4. Student-Course Report

day23_db=# \i 'C:/Users/Santhiya/Desktop/day-23-ai-integration-modern-java/sql/reports.sql'

 student_name |      course_name       | department | marks
--------------+------------------------+------------+-------
 Ajay         | Data Structures        | ECE        | 81.00
 Arun         | Java Programming       | CSE        | 85.00
 Arun         | Database Management    | CSE        | 78.00
 Divya        | Java Programming       | CSE        | 78.00
 Divya        | Database Management    | CSE        | 82.00
 Karthik      | Data Structures        | ECE        | 68.00
 Karthik      | Computer Networks      | ECE        | 74.00
 Meena        | Machine Learning       | AIDS       | 72.00
 Nisha        | Database Management    | CSE        | 89.00
 Priya        | Java Programming       | AIDS       | 92.00
 Priya        | Machine Learning       | AIDS       | 88.00
 Rahul        | Data Structures        | AIDS       | 91.00
 Rahul        | Machine Learning       | AIDS       | 88.00
 Sneha        | Computer Networks      | ECE        | 74.00
 Vijay        | Java Programming       | CSE        | 95.00
(15 rows)


## 5. Department-wise Report

day23_db=# SELECT s.department,
day23_db-# COUNT(DISTINCT s.student_id) AS total_students,
day23_db-# ROUND(AVG(e.marks), 2) AS average_marks
day23_db-# FROM students s
day23_db-# INNER JOIN enrollments e
day23_db-# ON s.student_id = e.student_id
day23_db-# GROUP BY s.department
day23_db-# ORDER BY s.department;

 department | total_students | average_marks
------------+----------------+--------------
 AIDS       |              3 |        86.20
 CSE        |              4 |        84.50
 ECE        |              3 |        74.00
(3 rows)


## 6. High-performing Courses

day23_db=# SELECT c.course_name,
day23_db-# COUNT(e.enrollment_id) AS total_enrollments,
day23_db-# ROUND(AVG(e.marks), 2) AS average_marks
day23_db-# FROM courses c
day23_db-# INNER JOIN enrollments e
day23_db-# ON c.course_id = e.course_id
day23_db-# GROUP BY c.course_id, c.course_name
day23_db-# HAVING AVG(e.marks) > 75
day23_db-# ORDER BY average_marks DESC;

      course_name       | total_enrollments | average_marks
------------------------+-------------------+--------------
 Java Programming       |                 4 |        87.50
 Database Management    |                 3 |        83.00
 Machine Learning       |                 3 |        82.67
 Data Structures        |                 3 |        80.00
(4 rows)


## 7. Final Validation

day23_db=# SELECT COUNT(*) FROM students;
 count
-------
    10
(1 row)

day23_db=# SELECT COUNT(*) FROM courses;
 count
-------
     5
(1 row)

day23_db=# SELECT COUNT(*) FROM enrollments;
 count
-------
    15
(1 row)

day23_db=# \q

PS C:\Users\Santhiya\Desktop\day-23-ai-integration-modern-java>
