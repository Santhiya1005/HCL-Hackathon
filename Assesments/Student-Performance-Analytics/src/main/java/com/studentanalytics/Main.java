package com.studentanalytics;

import com.studentanalytics.data.StudentData;
import com.studentanalytics.model.Student;
import com.studentanalytics.service.StudentService;
import com.studentanalytics.analytics.PerformanceAnalyzer;
import com.studentanalytics.report.PerformanceReport;

import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        List<Student> students = StudentData.STUDENTS;

        StudentService service = new StudentService(students);

        PerformanceAnalyzer analyzer =
            new PerformanceAnalyzer(students);

        System.out.println("============================================");
        System.out.println(" STUDENT PERFORMANCE ANALYTICS SYSTEM");
        System.out.println("============================================");

        System.out.println("\nTotal Students: " + students.size());

        // Display all students
        service.displayAllStudents();

        // Filter students above 75 percent
        System.out.println("\n========== STUDENTS ABOVE 75% ==========");

        service.filterAbove75Percent()
            .forEach(System.out::println);

        // Calculate average marks
        System.out.printf(
            "\nOverall Class Average: %.2f%n",
            service.calculateAverageMarks()
        );

        // Find topper
        System.out.println("\n========== CLASS TOPPER ==========");

        analyzer.findTopper().ifPresentOrElse(
            System.out::println,
            () -> System.out.println("No student records available")
        );

        // Group students by department
        System.out.println("\n========== DEPARTMENT-WISE STUDENTS ==========");

        analyzer.groupByDepartment().forEach((department, list) -> {
            System.out.println("\nDepartment: " + department);
            list.forEach(student ->
                System.out.println(student.getStudentName())
            );
        });

        // Sort students
        System.out.println("\n========== STUDENTS SORTED BY MARKS ==========");

        analyzer.sortByTotalMarks()
            .forEach(System.out::println);

        // Optional demonstration
        System.out.println("\n========== OPTIONAL DEMONSTRATION ==========");

        Optional<Student> found = service.findStudentById(103);

        found.ifPresentOrElse(
            student -> System.out.println("Student Found: " + student),
            () -> System.out.println("Student record not found")
        );

        Optional<Student> missing = service.findStudentById(999);

        System.out.println(
            "Unavailable Student: " +
            missing.map(Student::getStudentName).orElse("Record not found")
        );

        // CompletableFuture asynchronous report
        System.out.println("\n========== ASYNCHRONOUS REPORT ==========");
        System.out.println("Generating performance report...");

        PerformanceReport performanceReport =
            new PerformanceReport(analyzer);

        String report = performanceReport.generateReport().join();

        System.out.println(report);

        System.out.println("============================================");
        System.out.println(" APPLICATION EXECUTION COMPLETED");
        System.out.println("============================================");
    }
}
