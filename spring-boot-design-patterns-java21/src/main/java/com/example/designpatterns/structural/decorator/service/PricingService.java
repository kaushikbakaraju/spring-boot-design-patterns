package com.example.designpatterns.structural.decorator.service;

import com.example.designpatterns.structural.decorator.dao.PricedOrderRepository;
import com.example.designpatterns.structural.decorator.dto.PriceRequest;
import com.example.designpatterns.structural.decorator.implementation.*;
import com.example.designpatterns.structural.decorator.model.PricedOrder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.List;

@Service
public class PricingService {
    private final PricedOrderRepository repository;

    public PricingService(PricedOrderRepository repository) { this.repository = repository; }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            PriceRequest r1 = new PriceRequest(); r1.setProductName("Laptop"); r1.setBasePrice(new BigDecimal("999.99")); r1.setApplyTax(true); r1.setApplyShipping(true);
            calculateAndSave(r1);
            PriceRequest r2 = new PriceRequest(); r2.setProductName("Headphones"); r2.setBasePrice(new BigDecimal("149.99")); r2.setApplyTax(true); r2.setApplyDiscount(true); r2.setDiscountRate(new BigDecimal("0.20"));
            calculateAndSave(r2);
        }
    }

    @Transactional
    public PricedOrder calculateAndSave(PriceRequest request) {
        PriceCalculator calculator = new BasePriceCalculator(request.getBasePrice());
        if (request.isApplyDiscount()) calculator = new DiscountDecorator(calculator, request.getDiscountRate());
        if (request.isApplyTax()) calculator = new TaxDecorator(calculator, new BigDecimal("0.08"));
        if (request.isApplyShipping()) calculator = new ShippingDecorator(calculator, request.getShippingFee());

        BigDecimal finalPrice = calculator.calculate(request.getBasePrice());
        String breakdown = calculator.describe();

        return repository.save(new PricedOrder(request.getProductName(), request.getBasePrice(), finalPrice,
                request.isApplyTax(), request.isApplyDiscount(), request.isApplyShipping(), breakdown));
    }

    public List<PricedOrder> findAll() { return repository.findAll(); }
}
