package com.assignment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscountCalculatorTest {

    private final DiscountCalculator calculator = new DiscountCalculator();

    @Test
    void shouldApplyTenPercentDiscount() {
        assertEquals(900.0, calculator.calculateFinalAmount(1000.0));
    }

    @Test
    void shouldApplyDiscountAtMinimumEligibleAmount() {
        assertEquals(90.0, calculator.calculateFinalAmount(100.0));
    }

    @Test
    void shouldNotApplyDiscountBelowHundred() {
        assertEquals(90.0, calculator.calculateFinalAmount(90.0));
    }

    @Test
    void shouldRejectNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFinalAmount(-100));
    }
}
