## Assignment 1 – Functional Interfaces

Three functional interfaces are used:

1. **Predicate:** Used to test whether a student's marks are greater than or equal to 50. It returns a Boolean value and is applied using the `filter()` operation.
2. **Function:** Converts student objects into readable display strings containing their ID, name and marks. It is applied using `map()`.
3. **Consumer:** Accepts the converted student details and prints them using `forEach()`.

The program stores ten student records in a collection and displays only students who scored 50 or above.

## Assignment 2 – Modern Java Features

The second program demonstrates the following concepts:

- **Streams API:** Used to process student records. The `filter()` and `count()` operations calculate the number of passed students. `mapToDouble()` extracts marks, while `max()` and `average()` calculate the highest and average marks.
- **Optional:** Used with `findFirst()` to safely search for a student by ID without directly handling null values. `ifPresentOrElse()` handles both successful and unsuccessful searches.
- **Switch Expression:** Maps student marks to grades using concise switch syntax.
- **Text Blocks:** Creates a readable multiline student performance report.
- **Records:** Uses a Java record to represent student information with less boilerplate code.
