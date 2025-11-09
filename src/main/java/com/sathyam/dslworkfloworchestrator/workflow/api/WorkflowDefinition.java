package com.sathyam.dslworkfloworchestrator.workflow.api;

import java.util.List;

public class WorkflowDefinition {
    private String name;
    private String triggerEvent; // simple class simple name
    private List<WorkflowStep> steps;

    public WorkflowDefinition(String name, String triggerEvent, List<WorkflowStep> steps) {
        this.name = name;
        this.triggerEvent = triggerEvent;
        this.steps = steps;
    }

    public String getName() { return name; }
    public String getTriggerEvent() { return triggerEvent; }
    public List<WorkflowStep> getSteps() { return steps; }
}
