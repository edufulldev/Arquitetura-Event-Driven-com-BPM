package edu.dev.rest_camunda.consumer;

import edu.dev.rest_camunda.event.LoanCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class LoanEventConsumer {

    @KafkaListener(topics = "loan-created-topic", groupId = "loan-group")
    public void consume(LoanCreatedEvent event) {
        System.out.println("EVENT RECEIVED: " + event);
    }
}
