package com.sathyam.eventbus;

import com.sathyam.eventbus.handler.EventHandler;
import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class EventBus {
    private final Map<Class<? extends Event>, List<EventHandler<? extends Event>>> handlers = new HashMap<>();

    public synchronized <E extends Event> void register(Class<E> eventType, EventHandler<E> handler) {
        handlers.computeIfAbsent(eventType, k -> new ArrayList<>()).add(handler);
    }

    @SuppressWarnings("unchecked")
    public <E extends Event> void publish(E event) {
        List<EventHandler<? extends Event>> eventHandlers = handlers.get(event.getClass());
        if (eventHandlers != null) {
            for (EventHandler<? extends Event> handler : eventHandlers) {
                ((EventHandler<E>) handler).handle(event);
            }
        }
    }
}
