package com.example.designpatterns.creational.builder.service;

import com.example.designpatterns.common.exception.NotFoundException;
import com.example.designpatterns.creational.builder.dao.CustomerOrderRepository;
import com.example.designpatterns.creational.builder.dto.OrderRequest;
import com.example.designpatterns.creational.builder.implementation.CustomerOrderBuilder;
import com.example.designpatterns.creational.builder.model.CustomerOrder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class OrderBuilderService {

    private final CustomerOrderRepository repository;

    public OrderBuilderService(CustomerOrderRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            CustomerOrder o1 = new CustomerOrderBuilder("Alice Smith", "alice@example.com")
                    .shippingAddress("123 Main St, NY 10001")
                    .paymentMethod("CREDIT_CARD")
                    .addItem("Laptop", new BigDecimal("999.99"))
                    .addItem("Mouse", new BigDecimal("29.99"))
                    .promoCode("SAVE10")
                    .build();
            repository.save(o1);

            CustomerOrder o2 = new CustomerOrderBuilder("Bob Jones", "bob@example.com")
                    .shippingAddress("456 Oak Ave, LA 90001")
                    .billingAddress("PO Box 100, LA 90001")
                    .paymentMethod("PAYPAL")
                    .addItem("Headphones", new BigDecimal("149.99"))
                    .withGiftWrapping("Happy Birthday!")
                    .build();
            repository.save(o2);
        }
    }

    @Transactional
    public CustomerOrder buildOrder(OrderRequest request) {
        CustomerOrderBuilder builder = new CustomerOrderBuilder(request.getCustomerName(), request.getCustomerEmail())
                .shippingAddress(request.getShippingAddress());

        if (request.getBillingAddress() != null) builder.billingAddress(request.getBillingAddress());
        if (request.getPaymentMethod() != null) builder.paymentMethod(request.getPaymentMethod());
        if (request.getPromoCode() != null) builder.promoCode(request.getPromoCode());
        if (request.isGiftWrapping()) builder.withGiftWrapping(request.getGiftMessage());

        for (Map.Entry<String, BigDecimal> item : request.getItems().entrySet()) {
            builder.addItem(item.getKey(), item.getValue());
        }

        return repository.save(builder.build());
    }

    public List<CustomerOrder> findAll() { return repository.findAll(); }

    public CustomerOrder findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Order not found: " + id));
    }

    public List<CustomerOrder> findByEmail(String email) {
        return repository.findByCustomerEmail(email);
    }
}
