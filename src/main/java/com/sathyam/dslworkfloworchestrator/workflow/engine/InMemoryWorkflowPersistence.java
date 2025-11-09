package com.sathyam.dslworkfloworchestrator.workflow.engine;

import org.springframework.stereotype.Component;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryWorkflowPersistence implements WorkflowPersistence {
    private final ConcurrentHashMap<String, WorkflowInstance> store = new ConcurrentHashMap<>();

    @Override
    public void save(WorkflowInstance instance) {
        store.put(instance.getInstanceId(), instance);
    }

    @Override
    public WorkflowInstance find(String instanceId) {
        return store.get(instanceId);
    }
}
