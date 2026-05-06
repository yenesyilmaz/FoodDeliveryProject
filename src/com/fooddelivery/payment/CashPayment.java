package com.fooddelivery.payment;

public class CashPayment implements PaymentStrategy {
    private final double tenderedAmount;

    public CashPayment(double tenderedAmount) {
        this.tenderedAmount = tenderedAmount;
    }

    @Override
    public void processPayment(double amount) {
        if (tenderedAmount < amount) throw new IllegalArgumentException("Insufficient cash.");
        double change = tenderedAmount - amount;
        System.out.println("====================================");
        System.out.println("         CASH PAYMENT               ");
        System.out.println("====================================");
        System.out.printf("  Order Amount   : $%.2f%n", amount);
        System.out.printf("  Cash Tendered  : $%.2f%n", tenderedAmount);
        System.out.printf("  Change Due     : $%.2f%n", change);
        System.out.println("------------------------------------");
        System.out.println("  [INFO] Please have exact cash ready for the courier.");
        System.out.println("------------------------------------");
        System.out.printf("  SUCCESS: Cash payment of $%.2f confirmed.%n", amount);
        System.out.println("====================================\n");
    }
}