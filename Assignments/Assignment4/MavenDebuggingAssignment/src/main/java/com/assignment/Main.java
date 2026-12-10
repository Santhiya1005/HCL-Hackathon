package com.assignment;

public class Main {
    public static void main(String[] args) {
        double amount = 1000.0;

        DiscountCalculator calculator = new DiscountCalculator();
        double finalAmount = calculator.calculateFinalAmount(amount);

        System.out.println("Original Amount: " + amount);
        System.out.println("Final Amount after Discount: " + finalAmount);
    }
}
