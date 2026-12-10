
import java.util.*;
import java.util.function.*;

public class Assignment1 {

    public static void main(String[] args) {

        // Creating 10 students
        List<Student> students = Arrays.asList(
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

        // Predicate: Checks whether student passed
        Predicate<Student> passed = s -> s.getMarks() >= 50;

        // Function: Converts student details into a String
        Function<Student, String> display = s ->
            "ID: " + s.getStudentId()
            + ", Name: " + s.getName()
            + ", Marks: " + s.getMarks();

        // Consumer: Prints the student details
        Consumer<String> print = System.out::println;

        System.out.println("Students who scored 50 or above:");

        // Filtering, converting and printing
        students.stream()
                .filter(passed)
                .map(display)
                .forEach(print);
    }
}
