package com.sathyam.eventbus;

public class OrderPlacedEvent implements Event {
    private final String orderId;
    private final String customerEmail;

    public OrderPlacedEvent(String orderId, String customerEmail) {
        this.orderId = orderId;
        this.customerEmail = customerEmail;
    }

    public String getOrderId() { return orderId; }
    public String getCustomerEmail() { return customerEmail; }
}
