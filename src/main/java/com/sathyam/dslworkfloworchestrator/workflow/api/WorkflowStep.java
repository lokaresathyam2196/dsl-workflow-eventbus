package com.sathyam.dslworkfloworchestrator.workflow.api;

public class WorkflowStep {
    private String id;
    private String workerBean; // Spring bean name
    private int retry;

    public WorkflowStep(String id, String workerBean, int retry) {
        this.id = id;
        this.workerBean = workerBean;
        this.retry = retry;
    }

    public String getId() { return id; }
    public String getWorkerBean() { return workerBean; }
    public int getRetry() { return retry; }
}
