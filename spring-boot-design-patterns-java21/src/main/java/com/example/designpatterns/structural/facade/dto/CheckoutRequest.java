package com.example.designpatterns.structural.facade.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class CheckoutRequest {
    @NotBlank private String customerId;
    @NotBlank private String customerEmail;
    @NotBlank private String productId;
    @Min(1) private int quantity = 1;
    @NotNull @DecimalMin("0.01") private BigDecimal totalAmount;
    @NotBlank private String paymentToken;

    public CheckoutRequest() {}
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public String getPaymentToken() { return paymentToken; }
    public void setPaymentToken(String paymentToken) { this.paymentToken = paymentToken; }
}
