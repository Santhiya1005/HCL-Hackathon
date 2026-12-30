package com.assignment10.strategy;

public class FlatDiscount implements DiscountStrategy {

    @Override
    public double calculateDiscount(double amount) {
        return 100.0;
    }
}
