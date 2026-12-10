package com.studentanalytics.report;

import com.studentanalytics.model.Student;
import com.studentanalytics.analytics.PerformanceAnalyzer;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class PerformanceReport {

    private final PerformanceAnalyzer analyzer;

    public PerformanceReport(PerformanceAnalyzer analyzer) {
        this.analyzer = analyzer;
    }

    public CompletableFuture<String> generateReport() {

        return CompletableFuture.supplyAsync(() -> {

            StringBuilder report = new StringBuilder();

            report.append("\n========== PERFORMANCE REPORT ==========\n");

            report.append("\nDEPARTMENT-WISE STATISTICS\n");

            Map<String, Double> averages =
                analyzer.departmentAverage();

            Map<String, Long> counts =
                analyzer.departmentStudentCount();

            averages.forEach((department, average) ->
                report.append(String.format(
                    "%s | Students: %d | Average Marks: %.2f%n",
                    department, counts.get(department), average
                ))
            );

            report.append("\nTOPPER\n");

            analyzer.findTopper().ifPresentOrElse(
                student -> report.append(student).append("\n"),
                () -> report.append("No topper available\n")
            );

            report.append("\nTOP 3 STUDENTS\n");

            List<Student> sorted = analyzer.sortByTotalMarks();

            sorted.stream()
                .limit(3)
                .forEach(student ->
                    report.append(student).append("\n")
                );

            report.append("\nCOMPLETE RANK LIST\n");

            for (int i = 0; i < sorted.size(); i++) {
                report.append(i + 1)
                    .append(". ")
                    .append(sorted.get(i).getStudentName())
                    .append(" - ")
                    .append(sorted.get(i).getTotalMarks())
                    .append("/300\n");
            }

            return report.toString();
        });
    }
}
