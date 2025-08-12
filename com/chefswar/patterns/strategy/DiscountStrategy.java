package com.chefswar.patterns.strategy;
public interface DiscountStrategy {
    double calculateDiscount(double totalAmount);
    String getDiscountDescription();
}