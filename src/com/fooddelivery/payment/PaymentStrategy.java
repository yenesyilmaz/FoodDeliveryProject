package com.fooddelivery.payment;

public interface PaymentStrategy {
    void processPayment(double amount);
}