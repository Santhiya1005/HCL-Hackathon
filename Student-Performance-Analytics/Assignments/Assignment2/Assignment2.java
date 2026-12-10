
import java.util.*;
import java.util.stream.*;

public class Assignment2 {

    // Student record (Java 16+)
    record Student(int studentId, String name, double marks) {}

    public static void main(String[] args) {

        // Creating 10 students
        List<Student> students = List.of(
            new Student(101, "Arun", 85),
            new Student(102, "Priya", 45),
            new Student(103, "Santhiya", 92),
            new Student(104, "Kavin", 67),
            new Student(105, "Divya", 38),
            new Student(106, "Rahul", 75),
            new Student(107, "Sneha", 55),
            new Student(108, "Vijay", 42),
            new Student(109, "Meena", 88),
            new Student(110, "Ajay", 30)
        );

        // 1. Count passed students
        long passedCount = students.stream()
                .filter(s -> s.marks() >= 50)
                .count();

        // 2. Find highest mark
        OptionalDouble highestMark = students.stream()
                .mapToDouble(Student::marks)
                .max();

        // 3. Calculate average mark
        double averageMark = students.stream()
                .mapToDouble(Student::marks)
                .average()
                .orElse(0.0);

        // 4. Optional - Search student by ID
        int searchId = 103;

        Optional<Student> result = students.stream()
                .filter(s -> s.studentId() == searchId)
                .findFirst();

        System.out.println("Student Search:");

        result.ifPresentOrElse(
            s -> System.out.println(
                "Found: " + s.name() + ", Marks: " + s.marks()
            ),
            () -> System.out.println("Student not found")
        );

        // 5. Switch expression - Grade calculation
        System.out.println("\nStudent Grades:");

        students.forEach(s -> {

            String grade = switch ((int) s.marks() / 10) {
                case 10, 9 -> "A";
                case 8 -> "B";
                case 7 -> "C";
                case 6 -> "D";
                case 5 -> "E";
                default -> "F";
            };

            System.out.println(
                s.name() + " - " + s.marks() + " - Grade " + grade
            );
        });

        // 6. Text block - Student report
        String report = """
                =================================
                     STUDENT PERFORMANCE REPORT
                =================================
                Total Students : %d
                Passed Students: %d
                Failed Students: %d
                Highest Mark   : %.2f
                Average Mark   : %.2f
                =================================
                """.formatted(
                    students.size(),
                    passedCount,
                    students.size() - passedCount,
                    highestMark.orElse(0.0),
                    averageMark
                );

        System.out.println(report);
    }
}
