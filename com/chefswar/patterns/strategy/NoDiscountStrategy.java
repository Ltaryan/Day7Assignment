package com.chefswar.patterns.strategy;
public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscount(double totalAmount) {
        return 0.0;
    }

    @Override
    public String getDiscountDescription() {
        return "No Discount";
    }
}