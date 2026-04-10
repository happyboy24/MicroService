package com.ebunoluwa.portal.employee.infrastructure.messaging;

import com.ebunoluwa.portal.employee.application.dto.event.EmployeeCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EmployeeEventConsumer {

    @KafkaListener(topics = "employee-events", groupId = "employee-service-group")
    public void handleEmployeeCreated(EmployeeCreatedEvent event) {
        // Handle the event, e.g., log or perform some action
        System.out.println("Received employee created event: " + event);
    }
}