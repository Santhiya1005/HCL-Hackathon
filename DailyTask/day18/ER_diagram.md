**ER diagram:**

### Entities and Relationships

```text
             COLLEGE REGISTRATION ER DIAGRAM
             ===============================

+---------------------+
|       STUDENTS      |
+---------------------+
| PK student_id       |
|    student_name     |
|    student_email    |
+---------------------+
          | 1
          |
          | N
+---------------------+
|    REGISTRATIONS    |
+---------------------+
| PK,FK student_id    |
| PK,FK course_id     |
|    registration_date|
+---------------------+
          | N
          |
          | 1
+---------------------+
|       COURSES       |
+---------------------+
| PK course_id        |
|    course_name      |
|    course_fee       |
| FK faculty_id       |
+---------------------+
          | N
          |
          | 1
+---------------------+
|       FACULTY       |
+---------------------+
| PK faculty_id       |
|    faculty_name     |
+---------------------+

Relationships:
- Students to Registrations: 1:N
- Courses to Registrations: 1:N
- Faculty to Courses: 1:N
- Students to Courses: M:N

PK = Primary Key | FK = Foreign Key
```
