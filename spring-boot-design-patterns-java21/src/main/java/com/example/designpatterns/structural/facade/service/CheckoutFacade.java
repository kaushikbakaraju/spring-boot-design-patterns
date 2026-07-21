package com.example.designpatterns.structural.facade.service;

import com.example.designpatterns.structural.facade.dto.CheckoutRequest;
import com.example.designpatterns.structural.facade.dto.CheckoutResult;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Facade — simplifies the complex checkout process by coordinating
 * inventory check, payment processing, order creation, and notification.
 * Clients interact with one simple method instead of 4+ subsystem calls.
 */
@Service
public class CheckoutFacade {

    private final InventorySubsystem inventory;
    private final PaymentSubsystem payment;
    private final OrderSubsystem orderSystem;
    private final NotificationSubsystem notification;

    public CheckoutFacade(InventorySubsystem inventory, PaymentSubsystem payment,
                          OrderSubsystem orderSystem, NotificationSubsystem notification) {
        this.inventory = inventory; this.payment = payment;
        this.orderSystem = orderSystem; this.notification = notification;
    }

    public CheckoutResult checkout(CheckoutRequest request) {
        // Step 1: Check inventory
        boolean inStock = inventory.checkStock(request.getProductId(), request.getQuantity());
        if (!inStock) return CheckoutResult.failure("Product out of stock");

        // Step 2: Reserve items
        inventory.reserve(request.getProductId(), request.getQuantity());

        // Step 3: Process payment
        boolean paymentOk = payment.processPayment(request.getPaymentToken(), request.getTotalAmount());
        if (!paymentOk) {
            inventory.release(request.getProductId(), request.getQuantity());
            return CheckoutResult.failure("Payment declined");
        }

        // Step 4: Create order
        String orderId = orderSystem.createOrder(request.getCustomerId(), request.getProductId(), request.getQuantity(), request.getTotalAmount());

        // Step 5: Send confirmation
        notification.sendConfirmation(request.getCustomerEmail(), orderId);

        return CheckoutResult.success(orderId, request.getTotalAmount());
    }
}
