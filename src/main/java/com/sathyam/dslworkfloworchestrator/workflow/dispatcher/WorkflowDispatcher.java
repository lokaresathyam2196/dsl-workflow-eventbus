package com.sathyam.dslworkfloworchestrator.workflow.dispatcher;

import com.sathyam.dslworkfloworchestrator.workflow.api.WorkflowDSLRepository;
import com.sathyam.dslworkfloworchestrator.workflow.api.WorkflowDefinition;
import com.sathyam.dslworkfloworchestrator.workflow.engine.WorkflowEngine;
import com.sathyam.eventbus.handler.EventHandler;
import com.sathyam.eventbus.OrderPlacedEvent;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class WorkflowDispatcher implements EventHandler<OrderPlacedEvent> {

    private final WorkflowDSLRepository dslRepo;
    private final WorkflowEngine engine;

    public WorkflowDispatcher(WorkflowDSLRepository dslRepo, WorkflowEngine engine) {
        this.dslRepo = dslRepo;
        this.engine = engine;
    }

    @Override
    public void handle(OrderPlacedEvent event) {
        Optional<WorkflowDefinition> opt = dslRepo.loadAll().stream()
                .filter(w -> w.getTriggerEvent().equals(event.getClass().getSimpleName()))
                .findFirst();
        if (opt.isPresent()) {
            WorkflowDefinition def = opt.get();
            System.out.println("🚀 Starting workflow: " + def.getName());
            engine.startWorkflow(def, event);
        } else {
            System.out.println("ℹ️ No workflow defined for event " + event.getClass().getSimpleName());
        }
    }
}
