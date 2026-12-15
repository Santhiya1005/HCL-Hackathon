
package javaassessment;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student(1, "Arun", "CSE", 5, 85, 92),
                new Student(2, "Priya", "AIDS", 5, 92, 95),
                new Student(3, "Karthik", "ECE", 5, 68, 85),
                new Student(4, "Divya", "CSE", 5, 78, 90),
                new Student(5, "Rahul", "AIDS", 5, 88, 88),
                new Student(6, "Sneha", "ECE", 5, 74, 91),
                new Student(7, "Vijay", "CSE", 5, 95, 96),
                new Student(8, "Meena", "AIDS", 5, 72, 87),
                new Student(9, "Ajay", "ECE", 5, 81, 93),
                new Student(10, "Nisha", "CSE", 5, 89, 94)
        );

        StudentService service = new StudentService(students);

        // Display all students
        System.out.println("===== ALL STUDENTS =====");

        students.forEach(System.out::println);

        // Task 1: Filter students above 75
        System.out.println("\n===== STUDENTS ABOVE 75 MARKS =====");

        service.filterTopStudents()
                .forEach(System.out::println);

        // Task 2: Department-wise average
        System.out.println("\n===== DEPARTMENT-WISE AVERAGE =====");

        service.departmentAverage()
                .forEach((department, average) ->
                        System.out.printf("%s : %.2f%n", department, average));

        // Task 3: Top 3 students
        System.out.println("\n===== TOP 3 STUDENTS =====");

        service.topThreeStudents()
                .forEach(System.out::println);
    }
}
