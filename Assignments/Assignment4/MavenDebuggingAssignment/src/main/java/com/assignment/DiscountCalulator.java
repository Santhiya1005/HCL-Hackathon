package com.assignment;

public class DiscountCalculator {

    public double calculateFinalAmount(double amount) {

        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }

        double discount = 0;

        if (amount >= 100) {
            discount = amount * 0.10;
        }

        return amount - discount;
    }
}
