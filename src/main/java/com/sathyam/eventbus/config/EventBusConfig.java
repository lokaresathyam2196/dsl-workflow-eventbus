package com.sathyam.eventbus.config;

import com.sathyam.dslworkfloworchestrator.workflow.dispatcher.WorkflowDispatcher;
import com.sathyam.eventbus.EventBus;
import com.sathyam.eventbus.OrderPlacedEvent;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EventBusConfig {
    private final EventBus bus;
    private final WorkflowDispatcher dispatcher;

    public EventBusConfig(EventBus bus, WorkflowDispatcher dispatcher) {
        this.bus = bus;
        this.dispatcher = dispatcher;
    }

    @PostConstruct
    public void register() {
        bus.register(OrderPlacedEvent.class, dispatcher);
    }
}
