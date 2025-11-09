package com.sathyam.dslworkfloworchestrator.workflow.workers;

import com.sathyam.dslworkfloworchestrator.workflow.model.WorkflowContext;
import com.sathyam.eventbus.OrderPlacedEvent;
import org.springframework.stereotype.Component;

@Component("billingWorker")
public class BillingWorker implements WorkflowWorker {
    @Override
    public void execute(WorkflowContext context) {
        OrderPlacedEvent evt = (OrderPlacedEvent) context.getEvent();
        System.out.println("💰 [Worker] Generate invoice for order: " + evt.getOrderId());
    }
}
