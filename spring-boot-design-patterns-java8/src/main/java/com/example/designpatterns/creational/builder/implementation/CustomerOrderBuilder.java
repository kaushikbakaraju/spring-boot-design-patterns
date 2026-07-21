package com.example.designpatterns.creational.builder.implementation;

import com.example.designpatterns.creational.builder.model.CustomerOrder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Variation A: Fluent Builder — step-by-step construction of a complex CustomerOrder.
 * Mandatory fields enforced via constructor; optional fields via chainable methods.
 */
public class CustomerOrderBuilder {

    private final String customerName;
    private final String customerEmail;
    private final List<String> items = new ArrayList<>();
    private String shippingAddress;
    private String billingAddress;
    private String paymentMethod = "CREDIT_CARD";
    private String promoCode;
    private boolean giftWrapping = false;
    private String giftMessage;
    private BigDecimal totalAmount = BigDecimal.ZERO;

    public CustomerOrderBuilder(String customerName, String customerEmail) {
        if (customerName == null || customerName.isBlank()) throw new IllegalArgumentException("Customer name is required");
        if (customerEmail == null || customerEmail.isBlank()) throw new IllegalArgumentException("Customer email is required");
        this.customerName = customerName;
        this.customerEmail = customerEmail;
    }

    public CustomerOrderBuilder shippingAddress(String address) {
        this.shippingAddress = address;
        return this;
    }

    public CustomerOrderBuilder billingAddress(String address) {
        this.billingAddress = address;
        return this;
    }

    public CustomerOrderBuilder paymentMethod(String method) {
        this.paymentMethod = method;
        return this;
    }

    public CustomerOrderBuilder addItem(String item, BigDecimal price) {
        this.items.add(item + " ($" + price + ")");
        this.totalAmount = this.totalAmount.add(price);
        return this;
    }

    public CustomerOrderBuilder promoCode(String code) {
        this.promoCode = code;
        return this;
    }

    public CustomerOrderBuilder withGiftWrapping(String message) {
        this.giftWrapping = true;
        this.giftMessage = message;
        this.totalAmount = this.totalAmount.add(new BigDecimal("4.99"));
        return this;
    }

    public CustomerOrder build() {
        if (shippingAddress == null) throw new IllegalStateException("Shipping address is required");
        if (items.isEmpty()) throw new IllegalStateException("Order must have at least one item");

        CustomerOrder order = new CustomerOrder();
        order.setCustomerName(customerName);
        order.setCustomerEmail(customerEmail);
        order.setShippingAddress(shippingAddress);
        order.setBillingAddress(billingAddress != null ? billingAddress : shippingAddress);
        order.setPaymentMethod(paymentMethod);
        order.setPromoCode(promoCode);
        order.setGiftWrapping(giftWrapping);
        order.setGiftMessage(giftMessage);
        order.setTotalAmount(totalAmount);
        order.setItems(new ArrayList<>(items));
        order.setStatus("PENDING");
        order.setCreatedAt(LocalDateTime.now());
        return order;
    }
}
