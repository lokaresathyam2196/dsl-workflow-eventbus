package com.sathyam.dslworkfloworchestrator.workflow.engine;

public class WorkflowInstance {
    private final String instanceId;
    private final String workflowName;
    private int currentStepIndex;
    private WorkflowState state;
    private int retryCount;

    public WorkflowInstance(String instanceId, String workflowName) {
        this.instanceId = instanceId;
        this.workflowName = workflowName;
        this.currentStepIndex = 0;
        this.state = WorkflowState.RUNNING;
        this.retryCount = 0;
    }

    public String getInstanceId() { return instanceId; }
    public String getWorkflowName() { return workflowName; }
    public int getCurrentStepIndex() { return currentStepIndex; }
    public void setCurrentStepIndex(int idx) { this.currentStepIndex = idx; }
    public WorkflowState getState() { return state; }
    public void setState(WorkflowState state) { this.state = state; }
    public int getRetryCount() { return retryCount; }
    public void setRetryCount(int retryCount) { this.retryCount = retryCount; }
}
