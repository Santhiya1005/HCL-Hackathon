package com.studentanalytics.analytics;

import com.studentanalytics.model.Student;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Comparator;
import java.util.stream.Collectors;

public class PerformanceAnalyzer {

    private final List<Student> students;

    public PerformanceAnalyzer(List<Student> students) {
        this.students = students;
    }

    public Optional<Student> findTopper() {
        return students.stream()
            .max(Comparator.comparingDouble(Student::getTotalMarks));
    }

    public Map<String, List<Student>> groupByDepartment() {
        return students.stream()
            .collect(Collectors.groupingBy(Student::getDepartment));
    }

    public List<Student> sortByTotalMarks() {
        return students.stream()
            .sorted(Comparator.comparingDouble(Student::getTotalMarks)
            .reversed())
            .collect(Collectors.toList());
    }

    public Map<String, Double> departmentAverage() {
        return students.stream()
            .collect(Collectors.groupingBy(
                Student::getDepartment,
                Collectors.averagingDouble(Student::getAverageMarks)
            ));
    }

    public Map<String, Long> departmentStudentCount() {
        return students.stream()
            .collect(Collectors.groupingBy(
                Student::getDepartment,
                Collectors.counting()
            ));
    }
}
