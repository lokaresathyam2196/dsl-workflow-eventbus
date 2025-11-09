package com.sathyam.dslworkfloworchestrator.workflow.engine;

import com.sathyam.dslworkfloworchestrator.workflow.api.WorkflowDefinition;
import com.sathyam.dslworkfloworchestrator.workflow.api.WorkflowStep;
import com.sathyam.dslworkfloworchestrator.workflow.model.WorkflowContext;
import com.sathyam.dslworkfloworchestrator.workflow.workers.WorkflowWorker;
import com.sathyam.eventbus.Event;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.UUID;

@Component
public class WorkflowEngine {

    private final ApplicationContext ctx;
    private final WorkflowPersistence persistence;

    public WorkflowEngine(ApplicationContext ctx, WorkflowPersistence persistence) {
        this.ctx = ctx;
        this.persistence = persistence;
    }

    public String startWorkflow(WorkflowDefinition def, Object event) {
        String id = UUID.randomUUID().toString();
        WorkflowInstance instance = new WorkflowInstance(id, def.getName());
        persistence.save(instance);
        run(def, instance, event);
        return id;
    }

    public void run(WorkflowDefinition def, WorkflowInstance instance, Object event) {
        WorkflowContext wfCtx = new WorkflowContext((Event) event);
        List<WorkflowStep> steps = def.getSteps();

        while (instance.getCurrentStepIndex() < steps.size()) {
            WorkflowStep step = steps.get(instance.getCurrentStepIndex());
            try {
                WorkflowWorker worker = (WorkflowWorker) ctx.getBean(step.getWorkerBean());
                worker.execute(wfCtx);
                instance.setRetryCount(0);
                instance.setCurrentStepIndex(instance.getCurrentStepIndex() + 1);
                persistence.save(instance);
            } catch (Exception ex) {
                int retries = instance.getRetryCount();
                if (retries < step.getRetry()) {
                    System.out.println("⚠️ Step '" + step.getId() + "' failed. Retrying " + (retries+1) + "/" + step.getRetry());
                    instance.setRetryCount(retries + 1);
                    persistence.save(instance);
                    continue;
                } else {
                    System.out.println("❌ Step '" + step.getId() + "' failed permanently: " + ex.getMessage());
                    instance.setState(WorkflowState.FAILED);
                    persistence.save(instance);
                    return;
                }
            }
        }
        instance.setState(WorkflowState.SUCCESS);
        persistence.save(instance);
        System.out.println("✅ Workflow '" + def.getName() + "' completed. Instance: " + instance.getInstanceId());
    }
}
