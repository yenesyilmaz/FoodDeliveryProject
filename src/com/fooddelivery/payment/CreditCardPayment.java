package com.fooddelivery.payment;

public class CreditCardPayment implements PaymentStrategy {
    private final String cardHolderName;
    private final String maskedCardNumber;
    private final String expiryDate;

    public CreditCardPayment(String cardHolderName, String maskedCardNumber, String expiryDate) {
        this.cardHolderName = cardHolderName;
        this.maskedCardNumber = maskedCardNumber;
        this.expiryDate = expiryDate;
    }

    @Override
    public void processPayment(double amount) {
        validateCardDetails();
        System.out.println("====================================");
        System.out.println("       CREDIT CARD PAYMENT          ");
        System.out.println("====================================");
        System.out.printf("  Card Holder : %s%n", cardHolderName);
        System.out.printf("  Card Number : %s%n", maskedCardNumber);
        System.out.printf("  Expiry Date : %s%n", expiryDate);
        System.out.printf("  Amount      : $%.2f%n", amount);
        System.out.println("------------------------------------");
        System.out.println("  [1/3] Contacting payment gateway...");
        System.out.println("  [2/3] Authorising transaction with bank...");
        System.out.println("  [3/3] Transaction approved!");
        System.out.println("------------------------------------");
        System.out.printf("  SUCCESS: $%.2f charged to %s%n", amount, maskedCardNumber);
        System.out.println("====================================\n");
    }

    private void validateCardDetails() {
        if (cardHolderName == null || cardHolderName.isBlank()) throw new IllegalStateException("Card holder missing.");
        if (maskedCardNumber == null || maskedCardNumber.isBlank()) throw new IllegalStateException("Card number missing.");
        if (expiryDate == null || expiryDate.isBlank()) throw new IllegalStateException("Expiry date missing.");
    }
}