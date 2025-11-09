package com.sathyam.dslworkfloworchestrator.workflow.workers;

import com.sathyam.dslworkfloworchestrator.workflow.model.WorkflowContext;

public interface WorkflowWorker {
    void execute(WorkflowContext context) throws Exception;
}
