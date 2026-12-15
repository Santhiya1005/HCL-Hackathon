
# Day 24 – Assessment 2: SQL Checkpoint

## Objective
To demonstrate SQL skills using a Student Course Enrollment Management System.

## Technologies
- PostgreSQL 17
- SQL

## Database
`day24_db`

## Project Structure
```text
day-24-assessment-2-sql/
│
├── schema.sql
├── seed.sql
├── queries.sql
├── transactions.sql
├── output.md
└── README.md
```

## Tables
1. students – stores student details.
2. courses – stores course information.
3. enrollments – stores student course enrollment and marks.

## SQL Concepts Covered
- Database normalization (1NF, 2NF, 3NF)
- Primary and foreign keys
- NOT NULL, UNIQUE, CHECK and DEFAULT constraints
- INSERT and SELECT
- WHERE and BETWEEN
- INNER JOIN and LEFT JOIN
- GROUP BY and HAVING
- COUNT, AVG and MAX
- Subqueries
- Transactions
- SAVEPOINT, COMMIT and ROLLBACK

## Execution

Create the database:

```sql
CREATE DATABASE day24_db;
```

Connect to the database:

```sql
\c day24_db
```

Execute the files in order:

```sql
\i schema.sql
\i seed.sql
\i queries.sql
\i transactions.sql
```

## Initial Records
- Students: 10
- Courses: 5
- Enrollments: 15

## Expected Final Result
- All tables created successfully.
- Sample records inserted successfully.
- Business queries executed successfully.
- Transaction operations demonstrated.
- Final enrollment count: 16.

## Conclusion
Successfully completed the SQL checkpoint by implementing database design, constraints, joins, aggregation, subqueries and transaction management using PostgreSQL.
