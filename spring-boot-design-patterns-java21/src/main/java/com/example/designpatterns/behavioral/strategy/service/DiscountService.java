package com.example.designpatterns.behavioral.strategy.service;

import com.example.designpatterns.behavioral.strategy.dao.PurchaseOrderRepository;
import com.example.designpatterns.behavioral.strategy.dto.PurchaseRequest;
import com.example.designpatterns.behavioral.strategy.implementation.*;
import com.example.designpatterns.behavioral.strategy.model.PurchaseOrder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DiscountService {
    private final PurchaseOrderRepository repository;

    public DiscountService(PurchaseOrderRepository repository) { this.repository = repository; }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            purchase(buildReq("Laptop", new BigDecimal("999.99"), 1, "FLAT", new BigDecimal("50"), null, 0));
            purchase(buildReq("Headphones", new BigDecimal("149.99"), 2, "PERCENTAGE", null, new BigDecimal("20"), 0));
            purchase(buildReq("Phone Case", new BigDecimal("19.99"), 3, "LOYALTY", null, null, 8000));
        }
    }

    private PurchaseRequest buildReq(String name, BigDecimal price, int qty, String strategy, BigDecimal flat, BigDecimal pct, int points) {
        PurchaseRequest r = new PurchaseRequest();
        r.setProductName(name); r.setUnitPrice(price); r.setQuantity(qty); r.setDiscountStrategy(strategy);
        if (flat != null) r.setFlatDiscountAmount(flat);
        if (pct != null) r.setPercentageDiscount(pct);
        r.setLoyaltyPoints(points);
        return r;
    }

    @Transactional
    public PurchaseOrder purchase(PurchaseRequest request) {
        DiscountStrategy strategy = resolveStrategy(request);
        BigDecimal original = request.getUnitPrice().multiply(new BigDecimal(request.getQuantity()));
        BigDecimal finalPrice = strategy.apply(request.getUnitPrice(), request.getQuantity());

        PurchaseOrder order = new PurchaseOrder();
        order.setProductName(request.getProductName()); order.setUnitPrice(request.getUnitPrice());
        order.setQuantity(request.getQuantity()); order.setDiscountStrategy(strategy.getStrategyName());
        order.setOriginalTotal(original); order.setFinalPrice(finalPrice);
        order.setSavings(original.subtract(finalPrice)); order.setDiscountDescription(strategy.describe());
        order.setCreatedAt(LocalDateTime.now());
        return repository.save(order);
    }

    private DiscountStrategy resolveStrategy(PurchaseRequest req) {
        switch (req.getDiscountStrategy().toUpperCase()) {
            case "FLAT": return new FlatDiscountStrategy(req.getFlatDiscountAmount());
            case "PERCENTAGE": return new PercentageDiscountStrategy(req.getPercentageDiscount());
            case "LOYALTY": return new LoyaltyDiscountStrategy(req.getLoyaltyPoints());
            default: throw new IllegalArgumentException("Unknown strategy: " + req.getDiscountStrategy());
        }
    }

    public List<PurchaseOrder> findAll() { return repository.findAll(); }
}
