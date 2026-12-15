
# AI Usage and Validation Log

## Project: Day 23 – AI Integration (Modern Java + SQL)

**AI Tool Used:** GitHub Copilot

---

## 1. Java Stream Corrections

### Correction 1: Incorrect Sorting Order

**AI-generated code:**
```java
students.stream()
    .sorted(Comparator.comparingDouble(Student::getMarks))
    .limit(3)
    .collect(Collectors.toList());
```

**Issue:**
The code sorts marks in ascending order, returning the lowest three students instead of the top three.

**Corrected code:**
```java
students.stream()
    .sorted(Comparator.comparingDouble(Student::getMarks).reversed())
    .limit(3)
    .collect(Collectors.toList());
```

**Validation:**
Expected: Vijay (95), Priya (92), Nisha (89).

Actual: Vijay (95), Priya (92), Nisha (89).

**Status:** Corrected and verified.

---

### Correction 2: Unnecessary Side Effects

**AI-generated code:**
```java
List<Student> result = new ArrayList<>();

students.stream()
    .filter(s -> s.getMarks() > 75)
    .forEach(s -> result.add(s));
```

**Issue:**
The code uses an external mutable list and performs unnecessary side effects inside forEach.

**Corrected code:**
```java
List<Student> result = students.stream()
    .filter(s -> s.getMarks() > 75)
    .collect(Collectors.toList());
```

**Validation:**
Expected student count: 7.

Actual student count: 7.

**Status:** Corrected and verified.

---

## 2. SQL Corrections

### Correction 3: Incorrect JOIN Type

**AI-generated code:**
```sql
SELECT s.student_name, e.marks
FROM students s
LEFT JOIN enrollments e
ON s.student_id = e.student_id;
```

**Issue:**
LEFT JOIN includes students without enrollment records. The requirement asks only for students with matching enrollments.

**Corrected code:**
```sql
SELECT s.student_name, e.marks
FROM students s
INNER JOIN enrollments e
ON s.student_id = e.student_id;
```

**Validation:**
Expected rows: 15.

Actual rows: 15.

**Status:** Corrected and verified.

---

### Correction 4: Incorrect Aggregate Filtering

**AI-generated code:**
```sql
SELECT course_id, AVG(marks)
FROM enrollments
WHERE AVG(marks) > 75
GROUP BY course_id;
```

**Issue:**
Aggregate functions cannot be used in the WHERE clause. HAVING must be used to filter grouped results.

**Corrected code:**
```sql
SELECT course_id, AVG(marks)
FROM enrollments
GROUP BY course_id
HAVING AVG(marks) > 75;
```

**Validation:**
Expected qualifying courses: 4.

Actual qualifying courses: 4.

**Status:** Corrected and verified.

---

## 3. Summary

| Category | Corrections |
|---|---:|
| Java Streams | 2 |
| SQL Queries | 2 |
| Total | 4 |

## 4. Conclusion

GitHub Copilot was used to generate Java Stream pipelines and SQL reports.

The generated code was reviewed, tested against known expected results, and corrected wherever errors were identified.

Every AI-generated output was independently validated before acceptance.
