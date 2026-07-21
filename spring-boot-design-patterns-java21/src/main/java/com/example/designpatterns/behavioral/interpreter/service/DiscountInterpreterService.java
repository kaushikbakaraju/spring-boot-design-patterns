package com.example.designpatterns.behavioral.interpreter.service;

import com.example.designpatterns.behavioral.interpreter.dao.DiscountRuleRepository;
import com.example.designpatterns.behavioral.interpreter.implementation.*;
import com.example.designpatterns.behavioral.interpreter.model.DiscountRule;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DiscountInterpreterService {
    private final DiscountRuleRepository repository;

    public DiscountInterpreterService(DiscountRuleRepository repository) { this.repository = repository; }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            repository.save(new DiscountRule("VIP Flat", "FIXED:25", "Flat $25 off for VIP customers"));
            repository.save(new DiscountRule("Sale 15%", "PERCENT:15", "15% off everything"));
            repository.save(new DiscountRule("Summer Sale", "SEASONAL:SUMMER", "Summer seasonal discount"));
            repository.save(new DiscountRule("Black Friday", "SEASONAL:BLACK_FRIDAY", "Black Friday 50% off"));
        }
    }

    public Map<String, Object> evaluate(String expression, BigDecimal price, int quantity) {
        DiscountExpression expr = DiscountExpressionParser.parse(expression);
        BigDecimal originalTotal = price.multiply(new BigDecimal(quantity));
        BigDecimal discountedPrice = expr.interpret(price, quantity);
        Map<String, Object> result = new HashMap<>();
        result.put("expression", expression);
        result.put("description", expr.describe());
        result.put("originalTotal", originalTotal);
        result.put("discountedTotal", discountedPrice);
        result.put("savings", originalTotal.subtract(discountedPrice));
        return result;
    }

    @Transactional
    public DiscountRule saveRule(DiscountRule rule) { return repository.save(rule); }

    public List<DiscountRule> findAll() { return repository.findAll(); }
    public List<DiscountRule> findActive() { return repository.findByActive(true); }
}
