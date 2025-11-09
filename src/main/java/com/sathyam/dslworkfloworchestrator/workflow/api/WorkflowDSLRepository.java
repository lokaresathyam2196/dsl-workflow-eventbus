package com.sathyam.dslworkfloworchestrator.workflow.api;

import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.List;

@Component
public class WorkflowDSLRepository {

    // Hardcoded DSL for demo; replace with YAML/DB later
    public List<WorkflowDefinition> loadAll() {
        WorkflowDefinition orderWf = new WorkflowDefinition(
            "order_workflow",
            "OrderPlacedEvent",
            Arrays.asList(
                new WorkflowStep("notify_customer", "notificationWorker", 3),
                new WorkflowStep("generate_invoice", "billingWorker", 2),
                new WorkflowStep("update_analytics", "analyticsWorker", 0),
                new WorkflowStep("notify_warehouse", "warehouseWorker", 0)
            )
        );
        return Arrays.asList(orderWf);
    }
}
