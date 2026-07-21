package com.example.designpatterns.structural.adapter.service;

import com.example.designpatterns.common.exception.NotFoundException;
import com.example.designpatterns.structural.adapter.dao.PaymentRecordRepository;
import com.example.designpatterns.structural.adapter.dto.PaymentRequest;
import com.example.designpatterns.structural.adapter.implementation.*;
import com.example.designpatterns.structural.adapter.model.PaymentRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRecordRepository repository;
    private final PaymentGateway legacyAdapter;

    public PaymentService(PaymentRecordRepository repository) {
        this.repository = repository;
        this.legacyAdapter = new LegacyPaymentAdapter(new LegacyPaymentGateway());
    }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            charge(new PaymentRequest() {{ setCustomerId("CUST-001"); setPaymentToken("tok_123"); setAmount(new BigDecimal("99.99")); }});
            charge(new PaymentRequest() {{ setCustomerId("CUST-002"); setPaymentToken("tok_456"); setAmount(new BigDecimal("249.50")); }});
        }
    }

    @Transactional
    public PaymentRecord charge(PaymentRequest request) {
        PaymentResult result = legacyAdapter.charge(request.getCustomerId(), request.getAmount(), request.getPaymentToken());
        return repository.save(new PaymentRecord(
                request.getCustomerId(), result.getTransactionId(), result.getAuthorizationCode(),
                result.getAmount(), result.isSuccess() ? "APPROVED" : "DECLINED", "CHARGE", "LEGACY"
        ));
    }

    @Transactional
    public PaymentRecord refund(String transactionId, BigDecimal amount) {
        repository.findByTransactionId(transactionId)
                .orElseThrow(() -> new NotFoundException("Transaction not found: " + transactionId));
        PaymentResult result = legacyAdapter.refund(transactionId, amount);
        return repository.save(new PaymentRecord(
                "N/A", transactionId, null, amount, result.isSuccess() ? "REFUNDED" : "FAILED", "REFUND", "LEGACY"
        ));
    }

    public List<PaymentRecord> findAll() { return repository.findAll(); }

    public List<PaymentRecord> findByCustomer(String customerId) {
        return repository.findByCustomerId(customerId);
    }
}
