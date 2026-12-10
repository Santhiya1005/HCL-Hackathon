
package com.studentanalytics.service;

import com.studentanalytics.model.Student;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StudentService {

    private final List<Student> students;

    public StudentService(List<Student> students) {
        this.students = students;
    }

    public void displayAllStudents() {
        System.out.println("\n========== ALL STUDENT RECORDS ==========");

        students.forEach(System.out::println);
    }

    public List<Student> filterAbove75Percent() {
        Predicate<Student> above75 =
            student -> student.getPercentage() > 75;

        return students.stream()
            .filter(above75)
            .collect(Collectors.toList());
    }

    public double calculateAverageMarks() {
        return students.stream()
            .mapToDouble(Student::getAverageMarks)
            .average()
            .orElse(0.0);
    }

    public Optional<Student> findStudentById(int studentId) {
        return students.stream()
            .filter(student -> student.getStudentId() == studentId)
            .findFirst();
    }

    public List<Student> getStudents() {
        return students;
    }
}
