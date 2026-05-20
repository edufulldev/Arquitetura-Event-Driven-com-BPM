package edu.dev.rest_camunda.producer;

import edu.dev.rest_camunda.event.LoanCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoanEventProducer {

    private final KafkaTemplate<String, LoanCreatedEvent> kafkaTemplate;

    public void sendLoanCreatedEvent(LoanCreatedEvent event) {
        kafkaTemplate.send("loan-created-topic", event);
    }
}
