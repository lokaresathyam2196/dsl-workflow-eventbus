package com.sathyam.dslworkfloworchestrator.order;

import com.sathyam.eventbus.OrderPlacedEvent;
import com.sathyam.eventbus.publisher.EventPublisher;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final EventPublisher publisher;
    public OrderService(EventPublisher publisher) {
        this.publisher = publisher;
    }

    public void placeOrder(String orderId, String email) {
        System.out.println("🛒 Order placed: " + orderId);
        publisher.publish(new OrderPlacedEvent(orderId, email));
    }
}
