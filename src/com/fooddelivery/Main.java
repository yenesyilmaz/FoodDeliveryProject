package com.fooddelivery;

import com.fooddelivery.order.Courier;
import com.fooddelivery.order.Customer;
import com.fooddelivery.order.Order;
import com.fooddelivery.order.OrderStatus;
import com.fooddelivery.order.Restaurant;
import com.fooddelivery.payment.CreditCardPayment;
import com.fooddelivery.payment.DigitalWalletPayment;
import com.fooddelivery.payment.PaymentStrategy;

/**
 * SEN3006 - Software Architecture Project
 * Food Delivery System - Main Execution Class
 * * @author Burak Eyce (2366591)
 * @author Yusuf Enes Yılmaz (2200515)
 * @author Furkan
 */
public class Main {
    public static void main(String[] args) {
        printBanner("BAU FOOD DELIVERY SYSTEM — Full Lifecycle Demo");

        printSection("STEP 1: Creating system participants");
        // Müşteri olarak Enes'i atadık
        Customer customer = new Customer("Yusuf Enes Yilmaz", "+90-555-123-4567");
        // Restoran BAU kampüsünde bir yer oldu
        Restaurant restaurant = new Restaurant("BAU Software Burgers", "KITCHEN-SEN3006");
        // İlk kuryemiz Furkan
        Courier courier = new Courier("Furkan (Courier)", "Motorbike #34-BAU-01");

        System.out.println("  ✔ Participants created.");

        printSection("STEP 2: Selecting payment strategy → Digital Wallet");
        // Enes'in BAU mail adresiyle dijital cüzdan oluşturduk
        PaymentStrategy walletStrategy = new DigitalWalletPayment("Apple Pay", "enes.yilmaz@bau.edu.tr", 300.00);

        printSection("STEP 3: Creating the order");
        Order order = new Order("2x Double Burger, 1x Onion Rings, 2x Ayran", 280.50, walletStrategy);
        System.out.println("  ✔ Created: " + order);

        printSection("STEP 4: Attaching observers to order");
        order.attachObserver(customer);
        order.attachObserver(restaurant);
        order.attachObserver(courier);

        printSection("STEP 5: Processing payment");
        order.processOrderPayment();

        printSection("STEP 6: Status → PLACED");
        order.setStatus(OrderStatus.PLACED);

        printSection("STEP 7: Status → PREPARING");
        order.setStatus(OrderStatus.PREPARING);

        printSection("STEP 8: Customer switches payment strategy to Credit Card");
        // Enes ödeme yöntemini değiştiriyor
        PaymentStrategy cardStrategy = new CreditCardPayment("Yusuf Enes Yilmaz", "**** **** **** 2026", "06/28");
        order.setPaymentStrategy(cardStrategy);
        order.processOrderPayment();

        printSection("STEP 9: Courier reassigned — detaching original courier");
        order.detachObserver(courier);

        printSection("STEP 10: New courier assigned — attaching replacement");
        // Furkan'ın işi çıktı, siparişi takım lideri Burak devralıyor
        Courier replacementCourier = new Courier("Burak Eyce (Courier)", "Bicycle #SEN-3006");
        order.attachObserver(replacementCourier);

        printSection("STEP 11: Status → OUT_FOR_DELIVERY");
        order.setStatus(OrderStatus.OUT_FOR_DELIVERY);

        printSection("STEP 12: Status → DELIVERED");
        order.setStatus(OrderStatus.DELIVERED);

        printSection("FINAL ORDER SUMMARY");
        System.out.println("  " + order);
        printBanner("Demo Complete - Great job team!");
    }

    private static void printSection(String title) {
        System.out.println("\n┌─────────────────────────────────────────────────────────┐");
        System.out.println("│  " + title);
        System.out.println("└─────────────────────────────────────────────────────────┘");
    }

    private static void printBanner(String title) {
        System.out.println("\n╔═════════════════════════════════════════════════════════╗");
        System.out.println("║  " + title);
        System.out.println("╚═════════════════════════════════════════════════════════╝\n");
    }
}