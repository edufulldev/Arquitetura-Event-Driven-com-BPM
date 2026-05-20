package edu.dev.rest_camunda.event;

import java.math.BigDecimal;

public record LoanCreatedEvent(
        Long id,
        String customerName,
        BigDecimal amount,
        String status
) { }
