package edu.dev.rest_camunda.dto.response;

import java.math.BigDecimal;

public record LoanResponse(
        Long id,
        String customerName,
        BigDecimal amount,
        String status
) {
}
