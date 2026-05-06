package com.fooddelivery.order;

import com.fooddelivery.payment.PaymentStrategy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Order {
    private final String orderId;
    private final String itemDescription;
    private final double totalAmount;
    private OrderStatus status;
    private final List<OrderObserver> observers;
    private PaymentStrategy paymentStrategy;

    public Order(String itemDescription, double totalAmount, PaymentStrategy paymentStrategy) {
        this.orderId = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.itemDescription = itemDescription;
        this.totalAmount = totalAmount;
        this.paymentStrategy = paymentStrategy;
        this.observers = new ArrayList<>();
    }

    public void attachObserver(OrderObserver observer) {
        observers.add(observer);
        System.out.println("  [Order] Observer attached: " + observer.getClass().getSimpleName());
    }

    public void detachObserver(OrderObserver observer) {
        if (observers.remove(observer)) {
            System.out.println("  [Order] Observer detached: " + observer.getClass().getSimpleName());
        }
    }

    private void notifyObservers() {
        List<OrderObserver> snapshot = new ArrayList<>(observers);
        for (OrderObserver observer : snapshot) {
            observer.update(this);
        }
    }

    public void processOrderPayment() {
        if (paymentStrategy == null) throw new IllegalStateException("No payment strategy set.");
        System.out.printf("\n[Order #%s] Initiating payment of $%.2f...%n", orderId, totalAmount);
        paymentStrategy.processPayment(totalAmount);
        System.out.printf("[Order #%s] Payment step complete.%n\n", orderId);
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
        System.out.println("  [Order] Payment strategy updated to: " + paymentStrategy.getClass().getSimpleName());
    }

    public void setStatus(OrderStatus newStatus) {
        this.status = newStatus;
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║  ORDER #" + orderId + " → STATUS: " + status);
        System.out.println("╚══════════════════════════════════════════════╝");
        notifyObservers();
    }

    public String getOrderId() { return orderId; }
    public String getItemDescription() { return itemDescription; }
    public double getTotalAmount() { return totalAmount; }
    public OrderStatus getStatus() { return status; }
    public List<OrderObserver> getObservers() { return Collections.unmodifiableList(observers); }

    @Override
    public String toString() {
        return "Order{orderId='" + orderId + "', item='" + itemDescription + "', total=$" + totalAmount + ", status=" + status + "}";
    }
}