
package javaassessment;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StudentService {

    private List<Student> students;

    public StudentService(List<Student> students) {
        this.students = students;
    }

    // Task 1: Filter students scoring above 75
    public List<Student> filterTopStudents() {

        Predicate<Student> highScorer = student -> student.getMarks() > 75;

        return students.stream()
                .filter(highScorer)
                .collect(Collectors.toList());
    }

    // Task 2: Calculate department-wise average marks
    public Map<String, Double> departmentAverage() {

        return students.stream()
                .collect(Collectors.groupingBy(
                        Student::getDepartment,
                        Collectors.averagingDouble(Student::getMarks)
                ));
    }

    // Task 3: Find top 3 students based on marks
    public List<Student> topThreeStudents() {

        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getMarks).reversed())
                .limit(3)
                .collect(Collectors.toList());
    }
}
