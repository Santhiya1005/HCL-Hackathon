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


### Output

The ER diagram represents the final 3NF college registration database design.
