package edu.dev.rest_camunda.repository;

import edu.dev.rest_camunda.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository  extends JpaRepository<Loan, Long> {
}
