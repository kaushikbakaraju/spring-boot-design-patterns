package com.example.designpatterns.structural.decorator.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "priced_orders")
public class PricedOrder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productName;
    private BigDecimal basePrice;
    private BigDecimal finalPrice;
    private boolean taxApplied;
    private boolean discountApplied;
    private boolean shippingApplied;
    @Column(length = 500)
    private String priceBreakdown;
    private LocalDateTime createdAt;

    public PricedOrder() {}
    public PricedOrder(String productName, BigDecimal basePrice, BigDecimal finalPrice,
                       boolean taxApplied, boolean discountApplied, boolean shippingApplied, String breakdown) {
        this.productName = productName; this.basePrice = basePrice; this.finalPrice = finalPrice;
        this.taxApplied = taxApplied; this.discountApplied = discountApplied; this.shippingApplied = shippingApplied;
        this.priceBreakdown = breakdown; this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getProductName() { return productName; }
    public BigDecimal getBasePrice() { return basePrice; }
    public BigDecimal getFinalPrice() { return finalPrice; }
    public boolean isTaxApplied() { return taxApplied; }
    public boolean isDiscountApplied() { return discountApplied; }
    public boolean isShippingApplied() { return shippingApplied; }
    public String getPriceBreakdown() { return priceBreakdown; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
