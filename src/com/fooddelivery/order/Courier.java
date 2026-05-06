package com.fooddelivery.order;

public class Courier implements OrderObserver {
    private final String courierName;
    private final String vehicleInfo;

    public Courier(String courierName, String vehicleInfo) {
        this.courierName = courierName;
        this.vehicleInfo = vehicleInfo;
    }

    @Override
    public void update(Order order) {
        System.out.println("  [COURIER NOTIFICATION → " + courierName + " | " + vehicleInfo + "]");
        switch (order.getStatus()) {
            case PLACED:
                System.out.println("  📡 Standby alert: Order placed.");
                break;
            case PREPARING:
                System.out.println("  ⏳ Order is being prepared. Head to restaurant.");
                break;
            case OUT_FOR_DELIVERY:
                System.out.println("  🛵 DISPATCH: Order is assigned to you!");
                break;
            case DELIVERED:
                System.out.println("  ✅ Delivery confirmed. Great job!");
                break;
        }
    }

    public String getCourierName() { return courierName; }
}