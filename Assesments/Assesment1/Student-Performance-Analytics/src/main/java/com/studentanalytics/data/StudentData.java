package com.studentanalytics.data;

import com.studentanalytics.model.Student;
import java.util.List;

public class StudentData {

    public static final List<Student> STUDENTS = List.of(
        new Student(101, "Arun", "CSE", 5, 90, 85, 95),
        new Student(102, "Priya", "IT", 5, 80, 75, 85),
        new Student(103, "Karthik", "AIDS", 5, 95, 92, 98),
        new Student(104, "Divya", "CSE", 5, 70, 65, 75),
        new Student(105, "Rahul", "IT", 5, 88, 90, 86),
        new Student(106, "Meena", "ECE", 5, 60, 70, 65),
        new Student(107, "Vijay", "AIDS", 5, 85, 90, 88),
        new Student(108, "Sneha", "ECE", 5, 92, 95, 90),
        new Student(109, "Ajay", "CSE", 5, 55, 60, 65),
        new Student(110, "Nisha", "IT", 5, 98, 96, 94),
        new Student(111, "Sandy", "AIDS", 5, 100, 100, 100)
    );

    private StudentData() {
    }
}
