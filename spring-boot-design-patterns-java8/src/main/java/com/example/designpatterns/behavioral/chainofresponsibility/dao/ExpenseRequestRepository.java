package com.example.designpatterns.behavioral.chainofresponsibility.dao;

import com.example.designpatterns.behavioral.chainofresponsibility.model.ExpenseRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ExpenseRequestRepository extends JpaRepository<ExpenseRequest, Long> {
    List<ExpenseRequest> findByStatus(String status);
    List<ExpenseRequest> findByApprovalLevel(String level);
}
