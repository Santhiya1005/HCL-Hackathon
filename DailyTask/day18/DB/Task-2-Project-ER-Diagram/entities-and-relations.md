## 1. Core Entities

### Students
- student_id (Primary Key)
- student_name
- student_email

### Courses
- course_id (Primary Key)
- course_name
- course_fee
- faculty_id (Foreign Key)

### Faculty
- faculty_id (Primary Key)
- faculty_name

### Registrations
- student_id (Primary Key, Foreign Key)
- course_id (Primary Key, Foreign Key)
- registration_date

## 2. Primary Keys
- Students: student_id
- Courses: course_id
- Faculty: faculty_id
- Registrations: Composite Primary Key (student_id, course_id)

## 3. Foreign Keys
- Courses.faculty_id references Faculty.faculty_id
- Registrations.student_id references Students.student_id
- Registrations.course_id references Courses.course_id

## 4. Relationships and Cardinalities

1. Students to Registrations: One-to-Many (1:N)
   - One student can register for multiple courses.
   - Each registration belongs to one student.

2. Courses to Registrations: One-to-Many (1:N)
   - One course can have multiple student registrations.
   - Each registration belongs to one course.

3. Faculty to Courses: One-to-Many (1:N)
   - One faculty member can handle multiple courses.
   - Each course is assigned to one faculty member.

4. Students to Courses: Many-to-Many (M:N)
   - A student can register for multiple courses.
   - A course can have multiple students.
   - Registrations acts as the junction table.

## 5. Candidate Keys
- Students: student_id, student_email
- Courses: course_id
- Faculty: faculty_id
- Registrations: (student_id, course_id)

## 6. ER Diagram Structure

Students (1) ---- (N) Registrations
Courses (1) ---- (N) Registrations
Faculty (1) ---- (N) Courses

## 7. Normalisation

The final database design follows 3NF:
- 1NF: All attributes contain atomic values.
- 2NF: Partial dependencies are removed.
- 3NF: Transitive dependencies are removed.

## 8. Conclusion

The college registration database is divided into
four entities: Students, Courses, Faculty and Registrations.

Primary keys and foreign keys maintain data integrity.
The Registrations table resolves the many-to-many
relationship between Students and Courses.

The final design reduces data redundancy and
supports efficient database management.
