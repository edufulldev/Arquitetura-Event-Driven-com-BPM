package edu.dev.rest_camunda.service;

import edu.dev.rest_camunda.dto.request.CreateLoanRequest;
import edu.dev.rest_camunda.dto.response.LoanResponse;
import edu.dev.rest_camunda.entity.Loan;
import edu.dev.rest_camunda.event.LoanCreatedEvent;
import edu.dev.rest_camunda.producer.LoanEventProducer;
import edu.dev.rest_camunda.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanRepository repository;
    private final LoanEventProducer producer;

    public LoanResponse create(CreateLoanRequest request) {

        Loan loan = Loan.builder()
                .customerName(request.customerName())
                .amount(request.amount())
                .status("PENDING")
                .build();

        Loan savedLoan = repository.save(loan);

        // ENVIA EVENTO PARA O KAFKA
        producer.sendLoanCreatedEvent(

                new LoanCreatedEvent(
                        savedLoan.getId(),
                        savedLoan.getCustomerName(),
                        savedLoan.getAmount(),
                        savedLoan.getStatus()
                )
        );

        return mapToResponse(savedLoan);
    }

    public List<LoanResponse> findAll() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private LoanResponse mapToResponse(Loan loan) {

        return new LoanResponse(
                loan.getId(),
                loan.getCustomerName(),
                loan.getAmount(),
                loan.getStatus()
        );
    }
}