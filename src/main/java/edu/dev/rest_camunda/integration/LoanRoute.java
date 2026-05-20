package edu.dev.rest_camunda.integration;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.apache.camel.builder.RouteBuilder;
import org.camunda.bpm.engine.RuntimeService;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanRoute extends RouteBuilder {

    private final RuntimeService runtimeService;

    @Override
    public void configure() {

        from("kafka:loan-created-topic?brokers=localhost:9092")

                .log("🔥 EVENTO RECEBIDO DO KAFKA: ${body}")

                .process(exchange -> {

                    String body =
                            exchange.getIn().getBody(String.class);

                    ObjectMapper mapper = new ObjectMapper();

                    JsonNode json = mapper.readTree(body);

                    double amount =
                            json.get("amount").asDouble();

                    var variables =
                            new java.util.HashMap<String, Object>();

                    variables.put("amount", amount);

                    runtimeService.startProcessInstanceByKey(
                            "loan-approval-process",
                            variables
                    );

                })

                .log("✅ PROCESSO CAMUNDA INICIADO");
    }
}