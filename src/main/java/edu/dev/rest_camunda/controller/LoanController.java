package edu.dev.rest_camunda.controller;

import edu.dev.rest_camunda.dto.request.CreateLoanRequest;
import edu.dev.rest_camunda.dto.response.LoanResponse;
import edu.dev.rest_camunda.service.LoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService service;

    @PostMapping
    public ResponseEntity<LoanResponse> create(@RequestBody @Valid CreateLoanRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<LoanResponse>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }
}
