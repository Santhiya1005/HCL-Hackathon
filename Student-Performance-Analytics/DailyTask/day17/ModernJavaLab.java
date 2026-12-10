
import java.util.*;
import java.util.stream.*;

// 1. RECORDS
record Student(int id, String name, int marks) {

    // Compact constructor with validation
    Student {
        name = name.strip();

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid ID");
        }

        if (name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Invalid marks");
        }
    }
}

// 2. SEALED INTERFACE
sealed interface Shape permits Circle, Rectangle, Triangle {
    double area();
}

// Records implementing sealed interface
record Circle(double radius) implements Shape {

    Circle {
        if (radius <= 0) {
            throw new IllegalArgumentException("Invalid radius");
        }
    }

    public double area() {
        return Math.PI * radius * radius;
    }
}

record Rectangle(double length, double width) implements Shape {

    Rectangle {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Invalid dimensions");
        }
    }

    public double area() {
        return length * width;
    }
}

record Triangle(double base, double height) implements Shape {

    Triangle {
        if (base <= 0 || height <= 0) {
            throw new IllegalArgumentException("Invalid dimensions");
        }
    }

    public double area() {
        return 0.5 * base * height;
    }
}

// 3. SEALED INTERFACE FOR STATUS
sealed interface InvoiceStatus
        permits Paid, Pending, Cancelled {
}

record Paid() implements InvoiceStatus {}
record Pending() implements InvoiceStatus {}
record Cancelled() implements InvoiceStatus {}

// MAIN CLASS
public class ModernJavaLab {

    public static void main(String[] args) {

        // 4. RECORDS
        System.out.println("===== RECORDS =====");

        Student student = new Student(101, " Santhiya ", 95);

        System.out.println(student);
        System.out.println("Name: " + student.name());
        System.out.println("Marks: " + student.marks());

        // 5. TEXT BLOCKS
        System.out.println("\n===== TEXT BLOCKS =====");

        String email = """
                Hello %s,

                Your invoice has been generated successfully.

                Invoice Number: INV-101
                Amount: Rs. 5000

                Thank you!
                """.formatted(student.name());

        System.out.println(email);

        // 6. SWITCH EXPRESSIONS
        System.out.println("===== SWITCH EXPRESSIONS =====");

        int day = 3;

        String dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            default -> "Weekend";
        };

        System.out.println("Day: " + dayName);

        // 7. PATTERN MATCHING FOR INSTANCEOF
        System.out.println("\n===== PATTERN MATCHING INSTANCEOF =====");

        Object value = "Modern Java";

        if (value instanceof String str) {
            System.out.println("String length: " + str.length());
        }

        // 8. VAR KEYWORD
        System.out.println("\n===== VAR KEYWORD =====");

        var message = "Learning Java 21";
        var number = 100;
        var numbers = List.of(10, 20, 30);

        System.out.println(message);
        System.out.println(number);
        System.out.println(numbers);

        // 9. IMMUTABLE COLLECTIONS
        System.out.println("\n===== IMMUTABLE COLLECTIONS =====");

        List<String> names = List.of("Java", "Python", "C++");

        Set<Integer> ids = Set.of(101, 102, 103);

        Map<Integer, String> employees = Map.of(
                1, "Santhiya",
                2, "Arun",
                3, "Priya"
        );

        System.out.println(names);
        System.out.println(ids);
        System.out.println(employees);

        // Demonstrating UnsupportedOperationException
        try {
            names.add("JavaScript");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify immutable List.of collection!");
        }

        // 10. NEW STRING METHODS
        System.out.println("\n===== STRING METHODS =====");

        String input = "   Hello Modern Java   ";

        System.out.println("Original: [" + input + "]");

        System.out.println("strip(): [" + input.strip() + "]");

        System.out.println("isBlank(): " + "   ".isBlank());

        System.out.println("repeat(): " + "Java ".repeat(3));

        String text = """
                Java
                Python
                C++
                """;

        System.out.println("lines():");

        text.lines().forEach(System.out::println);

        // 11. PATTERN MATCHING WITH SWITCH
        System.out.println("\n===== PATTERN MATCHING SWITCH =====");

        List<Shape> shapes = List.of(
                new Circle(5),
                new Rectangle(10, 5),
                new Triangle(8, 6)
        );

        for (Shape shape : shapes) {

            double area = switch (shape) {

                case Circle c ->
                        Math.PI * c.radius() * c.radius();

                case Rectangle r ->
                        r.length() * r.width();

                case Triangle t ->
                        0.5 * t.base() * t.height();
            };

            System.out.println(
                    shape.getClass().getSimpleName()
                            + " Area: " + area
            );
        }

        // 12. SEALED STATUS + SWITCH
        System.out.println("\n===== SEALED STATUS =====");

        List<InvoiceStatus> statuses = List.of(
                new Paid(),
                new Pending(),
                new Cancelled()
        );

        for (InvoiceStatus status : statuses) {

            String result = switch (status) {
                case Paid p -> "Invoice Paid";
                case Pending p -> "Payment Pending";
                case Cancelled c -> "Invoice Cancelled";
            };

            System.out.println(result);
        }

        // 13. OPTIONAL MODERN API
        System.out.println("\n===== OPTIONAL =====");

        Optional<String> username = Optional.of("Santhiya");

        username.ifPresent(name ->
                System.out.println("Welcome " + name)
        );

        System.out.println("\n===== PROGRAM COMPLETED =====");
    }
}
