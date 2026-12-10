# Student Course Enrollment Management System

## Objective
Create a relational database to manage students, courses, and enrollments using MySQL.

## Tables
- Students - Stores student details.
- Courses - Stores course information.
- Enrollments - Connects students and courses using foreign keys.

## Concepts Covered
- Primary Keys and Foreign Keys
- WHERE, IN, BETWEEN, LIKE
- INNER JOIN and LEFT JOIN
- GROUP BY and HAVING
- COUNT() and AVG()
- COMMIT and ROLLBACK
- Database Transactions

## Files
- schema.sql - Creates database tables.
- seed.sql - Inserts sample records.
- select_queries.sql - Filtering queries.
- joins.sql - Join operations.
- aggregations.sql - Course-wise reports.
- transactions.sql - Transaction demonstrations.
- output.txt - Expected execution output.

## Execution
```bash
mysql -u root -p < schema.sql
mysql -u root -p < seed.sql
mysql -u root -p < select_queries.sql
mysql -u root -p < joins.sql
mysql -u root -p < aggregations.sql
mysql -u root -p < transactions.sql
```

## Learning Outcome
Learned relational database design, SQL queries, joins, aggregations, and transaction management using MySQL.

**Key Takeaway:** Foreign keys maintain relationships, and transactions maintain data consistency.
