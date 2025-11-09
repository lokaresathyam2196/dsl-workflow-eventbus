package com.sathyam.dslworkfloworchestrator.workflow.workers;

import com.sathyam.dslworkfloworchestrator.workflow.model.WorkflowContext;
import com.sathyam.eventbus.OrderPlacedEvent;
import org.springframework.stereotype.Component;

@Component("analyticsWorker")
public class AnalyticsWorker implements WorkflowWorker {
    @Override
    public void execute(WorkflowContext context) {
        OrderPlacedEvent evt = (OrderPlacedEvent) context.getEvent();
        System.out.println("📊 [Worker] Record analytics for order: " + evt.getOrderId());
    }
}
