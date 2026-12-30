package com.assignment10;

import com.assignment10.solid.*;
import com.assignment10.strategy.*;
import com.assignment10.service.CheckoutService;
import com.assignment10.patterns.PatternUseCases;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== SOLID PRINCIPLES =====");

        UserRegistrationService registrationService =
                new UserRegistrationService(
                        new UserValidator(),
                        new InMemoryUserRepository(),
                        new ConsoleEmailService()
                );

        registrationService.register("Santhiya", "santhiya@gmail.com");

        System.out.println("\n===== STRATEGY PATTERN =====");

        CheckoutService percentageCheckout =
                new CheckoutService(new PercentageDiscount());

        CheckoutService flatCheckout =
                new CheckoutService(new FlatDiscount());

        double amount = 1000;

        System.out.println("Original Amount: " + amount);

        System.out.println("After 10% Discount: "
                + percentageCheckout.calculateFinalAmount(amount));

        System.out.println("After Flat Discount: "
                + flatCheckout.calculateFinalAmount(amount));

        System.out.println("\n===== DESIGN PATTERNS =====");

        new PatternUseCases().explainPatterns();

        System.out.println("\nApplication executed successfully.");
    }
}
