package com.assignment10.service;

import com.assignment10.strategy.DiscountStrategy;

public class CheckoutService {

    private final DiscountStrategy discountStrategy;

    public CheckoutService(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateFinalAmount(double amount) {

        double discount = discountStrategy.calculateDiscount(amount);
        return amount - discount;
    }
}
