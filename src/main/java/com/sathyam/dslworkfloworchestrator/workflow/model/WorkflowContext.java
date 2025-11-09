package com.sathyam.dslworkfloworchestrator.workflow.model;

import com.sathyam.eventbus.Event;

import java.util.HashMap;
import java.util.Map;

public class WorkflowContext {
    private final Event event;
    private final Map<String, Object> data = new HashMap<>();

    public WorkflowContext(Event event) { this.event = event; }
    public Event getEvent() { return event; }
    public void put(String key, Object value) { data.put(key, value); }
    public Object get(String key) { return data.get(key); }
}
