package com.example.designpatterns.behavioral.chainofresponsibility.service;

import com.example.designpatterns.behavioral.chainofresponsibility.dao.ExpenseRequestRepository;
import com.example.designpatterns.behavioral.chainofresponsibility.implementation.*;
import com.example.designpatterns.behavioral.chainofresponsibility.model.ExpenseRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ExpenseApprovalService {
    private final ExpenseRequestRepository repository;
    private final ApprovalHandler chain;

    public ExpenseApprovalService(ExpenseRequestRepository repository) {
        this.repository = repository;
        ManagerHandler manager = new ManagerHandler();
        DirectorHandler director = new DirectorHandler();
        VpHandler vp = new VpHandler();
        manager.setNext(director).setNext(vp);
        this.chain = manager;
    }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            submit(new ExpenseRequest("Alice", "Engineering", new BigDecimal("500"), "Team lunch"));
            submit(new ExpenseRequest("Bob", "Sales", new BigDecimal("5000"), "Conference sponsorship"));
            submit(new ExpenseRequest("Carol", "Marketing", new BigDecimal("25000"), "Marketing campaign"));
        }
    }

    @Transactional
    public ExpenseRequest submit(ExpenseRequest request) {
        ExpenseRequest saved = repository.save(request);
        chain.handle(saved);
        return repository.save(saved);
    }

    public List<ExpenseRequest> findAll() { return repository.findAll(); }
    public List<ExpenseRequest> findByStatus(String status) { return repository.findByStatus(status); }
}
