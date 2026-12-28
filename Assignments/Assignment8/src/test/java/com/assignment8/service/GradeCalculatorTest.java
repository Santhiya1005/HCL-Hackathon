package com.assignment8.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {
    private final GradeCalculator calculator = new GradeCalculator();

    @ParameterizedTest
    @CsvSource({
        "0, FAIL",
        "49, FAIL",
        "50, PASS",
        "74, PASS",
        "75, DISTINCTION",
        "100, DISTINCTION"
    })
    void shouldCalculateGradeForBoundaryMarks(int marks, String expected) {
        assertEquals(expected, calculator.calculateGrade(marks));
    }

    @Test
    void shouldRejectMarksAbove100() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateGrade(101));
    }

    @Test
    void shouldRejectNegativeMarks() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateGrade(-1));
    }
}
