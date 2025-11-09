package com.sathyam.eventbus.publisher;

import com.sathyam.eventbus.Event;
import com.sathyam.eventbus.EventBus;
import org.springframework.stereotype.Service;

@Service
public class EventPublisher {
    private final EventBus eventBus;

    public EventPublisher(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    public void publish(Event event) {
        eventBus.publish(event);
    }
}
