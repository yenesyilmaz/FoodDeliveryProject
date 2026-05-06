package com.fooddelivery.order;

public class Customer implements OrderObserver {
    private final String name;
    private final String phoneNumber;

    public Customer(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(Order order) {
        System.out.println("  [CUSTOMER NOTIFICATION → " + name + " (" + phoneNumber + ")]");
        switch (order.getStatus()) {
            case PLACED:
                System.out.println("  ✔ Your order #" + order.getOrderId() + " has been placed successfully!");
                break;
            case PREPARING:
                System.out.println("  🍳 The restaurant is now preparing your order.");
                break;
            case OUT_FOR_DELIVERY:
                System.out.println("  🛵 Your order is on its way!");
                break;
            case DELIVERED:
                System.out.println("  ✅ Order delivered. Enjoy your meal!");
                break;
        }
    }

    public String getName() { return name; }
}