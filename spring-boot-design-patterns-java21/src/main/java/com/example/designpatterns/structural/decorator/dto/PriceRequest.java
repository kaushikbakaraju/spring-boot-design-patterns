package com.example.designpatterns.structural.decorator.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class PriceRequest {
    @NotBlank private String productName;
    @NotNull @DecimalMin("0.01") private BigDecimal basePrice;
    private boolean applyTax = true;
    private boolean applyDiscount = false;
    private BigDecimal discountRate = new BigDecimal("0.10");
    private boolean applyShipping = false;
    private BigDecimal shippingFee = new BigDecimal("9.99");

    public PriceRequest() {}
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public BigDecimal getBasePrice() { return basePrice; }
    public void setBasePrice(BigDecimal basePrice) { this.basePrice = basePrice; }
    public boolean isApplyTax() { return applyTax; }
    public void setApplyTax(boolean applyTax) { this.applyTax = applyTax; }
    public boolean isApplyDiscount() { return applyDiscount; }
    public void setApplyDiscount(boolean applyDiscount) { this.applyDiscount = applyDiscount; }
    public BigDecimal getDiscountRate() { return discountRate; }
    public void setDiscountRate(BigDecimal discountRate) { this.discountRate = discountRate; }
    public boolean isApplyShipping() { return applyShipping; }
    public void setApplyShipping(boolean applyShipping) { this.applyShipping = applyShipping; }
    public BigDecimal getShippingFee() { return shippingFee; }
    public void setShippingFee(BigDecimal shippingFee) { this.shippingFee = shippingFee; }
}
