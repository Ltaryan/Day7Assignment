package com.chefswar.patterns.observer;

public interface PriceObserver {
    void onPriceUpdate(String dishName, double newPrice, String restaurantId);
}