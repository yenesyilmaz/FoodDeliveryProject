package com.fooddelivery.order;

public interface OrderObserver {
    void update(Order order);
}