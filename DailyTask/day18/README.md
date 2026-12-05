# Day 18 – Relational Database Concepts

## Task 1 – Normalisation Workshop

**Objective:** Convert the flat `college_registrations` table into 3NF.

**Files:**
- `college_registrations_flat.sql`
- `1NF.sql`
- `2NF.sql`
- `3NF.sql`

**Concepts Covered:**
- First Normal Form (1NF)
- Second Normal Form (2NF)
- Third Normal Form (3NF)
- Primary Keys and Foreign Keys
- Partial and Transitive Dependencies

**Output Screenshot:**

<img width="1672" height="941" alt="image" src="https://github.com/user-attachments/assets/04fcb9ea-a143-4ff9-a303-ad153bd44ce5" />

---

## Task 2 – College Registration ER Diagram

**Objective:** Design an ER diagram for the normalised college registration database.

**Entities:**
- Students
- Courses
- Faculty
- Registrations

**Relationships:**
- Students – Registrations (1:N)
- Courses – Registrations (1:N)
- Faculty – Courses (1:N)
- Students – Courses (M:N)

**Keys:** Primary Keys, Foreign Keys and Composite Primary Key.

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

### Output

The ER diagram represents the final 3NF college registration database design.
