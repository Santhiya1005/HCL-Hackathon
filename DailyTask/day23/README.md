## Objective
To use GitHub Copilot to generate Java Stream pipelines and SQL reports, validate AI-generated code, identify errors, and correct them using known test results.

## Technologies Used
- Java 21
- Java Stream API
- Predicate and Comparator
- PostgreSQL
- SQL Joins and Aggregations
- GitHub Copilot

## Project Structure

```text
day-23-ai-integration-modern-java/
│
├── java/
│   ├── Student.java
│   ├── StudentService.java
│   └── Main.java
│
├── sql/
│   ├── schema.sql
│   ├── seed.sql
│   └── reports.sql
│
├── test-data/
│   └── expected-results.md
│
├── AI-USAGE.md
├── output.md
└── README.md
```

## Java Features Implemented

1. Filter students scoring above 75 using Predicate and Streams.
2. Calculate department-wise average marks using groupingBy() and averagingDouble().
3. Find the top 3 students using Comparator and Streams.

## SQL Features Implemented

1. Created Students, Courses, and Enrollments tables.
2. Inserted 10 students, 5 courses, and 15 enrollment records.
3. Generated student-course reports using INNER JOIN.
4. Calculated department-wise averages using GROUP BY and AVG().
5. Filtered high-performing courses using HAVING.

## AI Validation

GitHub Copilot was used to generate Java Stream operations and SQL queries.

Four AI-generated code issues were documented and corrected:

- Incorrect sorting order in Java Streams.
- Unnecessary side effects using forEach().
- Incorrect SQL JOIN type.
- Incorrect use of WHERE instead of HAVING.

All corrected outputs were checked against expected results.

## Execution

### Java

```bash
javac -d . Student.java StudentService.java Main.java
java javaassessment.Main
```

### PostgreSQL

```sql
\i 'path/to/schema.sql'
\i 'path/to/seed.sql'
\i 'path/to/reports.sql'
```

## Validation Results

| Test | Expected Result |
|---|---|
| Students above 75 | 7 |
| Department averages | 3 departments |
| Top performers | 3 students |
| Student records | 10 |
| Course records | 5 |
| Enrollment records | 15 |
| Student-course report | 15 rows |
| High-performing courses | 4 rows |

## Conclusion

This assessment demonstrates the practical use of AI-assisted coding with Modern Java and SQL. It focuses on reviewing AI-generated code, identifying logical errors, correcting them, and validating the final results independently.
