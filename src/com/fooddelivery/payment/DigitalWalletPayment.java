package com.fooddelivery.payment;

public class DigitalWalletPayment implements PaymentStrategy {
    private final String walletProvider;
    private final String accountEmail;
    private final double walletBalance;

    public DigitalWalletPayment(String walletProvider, String accountEmail, double walletBalance) {
        this.walletProvider = walletProvider;
        this.accountEmail = accountEmail;
        this.walletBalance = walletBalance;
    }

    @Override
    public void processPayment(double amount) {
        if (walletBalance < amount) throw new IllegalStateException("Insufficient balance.");
        String paymentToken = walletProvider.toUpperCase() + "-TOKEN-" + Integer.toHexString((int)(System.currentTimeMillis() % 0xFFFF));

        System.out.println("====================================");
        System.out.println("      DIGITAL WALLET PAYMENT        ");
        System.out.println("====================================");
        System.out.printf("  Provider      : %s%n", walletProvider);
        System.out.printf("  Account       : %s%n", accountEmail);
        System.out.printf("  Amount        : $%.2f%n", amount);
        System.out.printf("  Payment Token : %s%n", paymentToken);
        System.out.println("------------------------------------");
        System.out.println("  [1/3] Authenticating...");
        System.out.println("  [2/3] Verifying token...");
        System.out.println("  [3/3] Funds transferred!");
        System.out.println("------------------------------------");
        System.out.printf("  SUCCESS: $%.2f paid via %s%n", amount, walletProvider);
        System.out.println("====================================\n");
    }
}