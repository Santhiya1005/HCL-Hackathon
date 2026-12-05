# Day 17 – Java 9–21 Modern Features Lab

## Overview

This project demonstrates modern Java features introduced between Java 9 and Java 21 through practical implementations. It focuses on writing cleaner, more concise, maintainable, and type-safe Java code using modern language enhancements and APIs.

## Technologies Used

- Java 21
- JDK 21
- Object-Oriented Programming
- Modern Java APIs

## Concepts Covered

### 1. Records (Java 16)
- Simplifies DTO-like classes by reducing boilerplate code.
- Automatically generates constructors, accessors, `equals()`, `hashCode()`, and `toString()`.
- Uses compact constructors for validation and data normalization.

### 2. Sealed Interfaces (Java 17)
- Restricts which classes can implement an interface.
- Uses the `sealed` and `permits` keywords.
- Implemented using `Shape` and `InvoiceStatus` interfaces.

### 3. Switch Expressions (Java 14)
- Returns values directly from switch statements.
- Uses arrow (`->`) syntax.
- Improves readability and reduces unnecessary break statements.

### 4. Pattern Matching for instanceof (Java 16)
- Combines type checking and variable declaration.
- Eliminates explicit type casting.

### 5. Pattern Matching for switch (Java 21)
- Matches objects based on their types.
- Supports exhaustive pattern matching with sealed hierarchies.
- Implemented to calculate the areas of different shapes.

### 6. Text Blocks (Java 15)
- Uses triple double quotes (`"""`).
- Simplifies multiline string creation.
- Implemented an invoice email template.

### 7. var Keyword (Java 10)
- Supports local variable type inference.
- Allows the compiler to determine variable types from their initial values.

### 8. Immutable Collections (Java 9)
- `List.of()` – Creates immutable lists.
- `Set.of()` – Creates immutable sets.
- `Map.of()` – Creates immutable maps.
- Demonstrates `UnsupportedOperationException` when attempting to modify immutable collections.

### 9. Modern String APIs

| Method | Purpose |
|---|---|
| `strip()` | Removes leading and trailing Unicode whitespace |
| `isBlank()` | Checks whether a string is empty or contains only whitespace |
| `lines()` | Returns a stream of lines |
| `repeat()` | Repeats a string a specified number of times |

### 10. Optional
- Demonstrates safe handling of optional values.
- Uses `ifPresent()` to execute operations when a value exists.

## Practical Implementation – Shape & Invoice Lab

The project combines multiple modern Java features into a practical implementation.

**Shape Lab:**
- Created a sealed `Shape` interface permitting `Circle`, `Rectangle`, and `Triangle`.
- Implemented shapes using Java