package com.fooddelivery.order;

public class Restaurant implements OrderObserver {
    private final String restaurantName;
    private final String kitchenContact;

    public Restaurant(String restaurantName, String kitchenContact) {
        this.restaurantName = restaurantName;
        this.kitchenContact = kitchenContact;
    }

    @Override
    public void update(Order order) {
        System.out.println("  [RESTAURANT NOTIFICATION → " + restaurantName + "]");
        switch (order.getStatus()) {
            case PLACED:
                System.out.println("  📋 NEW ORDER RECEIVED! ACTION REQUIRED.");
                break;
            case PREPARING:
                System.out.println("  👨‍🍳 Order entered the preparation queue.");
                break;
            case OUT_FOR_DELIVERY:
                System.out.println("  📦 Order collected by courier.");
                break;
            case DELIVERED:
                System.out.println("  ✅ Order delivered. Updating records.");
                break;
        }
    }

    public String getRestaurantName() { return restaurantName; }
}