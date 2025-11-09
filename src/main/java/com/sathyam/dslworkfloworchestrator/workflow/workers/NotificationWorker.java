package com.sathyam.dslworkfloworchestrator.workflow.workers;

import com.sathyam.dslworkfloworchestrator.workflow.model.WorkflowContext;
import com.sathyam.eventbus.OrderPlacedEvent;
import org.springframework.stereotype.Component;

@Component("notificationWorker")
public class NotificationWorker implements WorkflowWorker {
    @Override
    public void execute(WorkflowContext context) {
        OrderPlacedEvent evt = (OrderPlacedEvent) context.getEvent();
        System.out.println("📩 [Worker] Email to: " + evt.getCustomerEmail());
    }
}
