package com.example.designpatterns.behavioral.strategy.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class PurchaseRequest {
    @NotBlank private String productName;
    @NotNull @DecimalMin("0.01") private BigDecimal unitPrice;
    @Min(1) private int quantity = 1;
    @NotBlank private String discountStrategy;
    private BigDecimal flatDiscountAmount = new BigDecimal("10.00");
    private BigDecimal percentageDiscount = new BigDecimal("15");
    private int loyaltyPoints = 5000;

    public PurchaseRequest() {}
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getDiscountStrategy() { return discountStrategy; }
    public void setDiscountStrategy(String discountStrategy) { this.discountStrategy = discountStrategy; }
    public BigDecimal getFlatDiscountAmount() { return flatDiscountAmount; }
    public void setFlatDiscountAmount(BigDecimal flatDiscountAmount) { this.flatDiscountAmount = flatDiscountAmount; }
    public BigDecimal getPercentageDiscount() { return percentageDiscount; }
    public void setPercentageDiscount(BigDecimal percentageDiscount) { this.percentageDiscount = percentageDiscount; }
    public int getLoyaltyPoints() { return loyaltyPoints; }
    public void setLoyaltyPoints(int loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }
}
