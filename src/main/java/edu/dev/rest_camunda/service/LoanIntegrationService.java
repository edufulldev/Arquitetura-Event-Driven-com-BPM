package edu.dev.rest_camunda.service;

import org.apache.camel.CamelContext;
import org.apache.camel.ProducerTemplate;
import org.springframework.stereotype.Service;

@Service
public class LoanIntegrationService {

    private final ProducerTemplate producerTemplate;

    public LoanIntegrationService(CamelContext camelContext) {
        this.producerTemplate = camelContext.createProducerTemplate();
    }

    public String processLoan(Object loanRequest) {

        return producerTemplate.requestBody(
                "direct:create-loan",
                loanRequest,
                String.class
        );
    }
}