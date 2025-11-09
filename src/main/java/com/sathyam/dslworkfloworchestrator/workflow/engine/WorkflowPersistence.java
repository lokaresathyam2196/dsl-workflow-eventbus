package com.sathyam.dslworkfloworchestrator.workflow.engine;

public interface WorkflowPersistence {
    void save(WorkflowInstance instance);
    WorkflowInstance find(String instanceId);
}
