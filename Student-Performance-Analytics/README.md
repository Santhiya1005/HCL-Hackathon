# Student Performance Analytics and Management System

## Description
A Java application that manages student academic records and generates performance analytics using modern Java features.

## Technologies
- Java 21
- Collections Framework
- Stream API
- Lambda Expressions
- Method References
- Predicate
- Comparator
- Optional
- Collectors
- Immutable Collections
- CompletableFuture

## Features
1. Manage student records.
2. Display all student details.
3. Filter students scoring above 75%.
4. Calculate average marks.
5. Identify the class topper.
6. Group students by department.
7. Sort students by total marks.
8. Handle unavailable student records using Optional.
9. Generate department-wise statistics.
10. Generate reports asynchronously.

## Project Structure
```text
src/main/java/com/studentanalytics/
├── Main.java
├── model/Student.java
├── data/StudentData.java
├── service/StudentService.java
├── analytics/PerformanceAnalyzer.java
└── report/PerformanceReport.java
```

## Run
Requires JDK 21 or later.

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object FullName)
java -cp out com.studentanalytics.Main
```

## Author
Java Application Development Assessment
