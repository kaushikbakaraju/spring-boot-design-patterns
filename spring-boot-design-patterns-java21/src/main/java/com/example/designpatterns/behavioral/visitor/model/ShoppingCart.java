package com.example.designpatterns.behavioral.visitor.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "shopping_carts")
public class ShoppingCart {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customerId;
    private LocalDateTime createdAt;

    @Transient
    private List<CartItem> items = new ArrayList<>();
    @Transient
    private BigDecimal subtotal = BigDecimal.ZERO;
    @Transient
    private BigDecimal tax = BigDecimal.ZERO;
    @Transient
    private BigDecimal discount = BigDecimal.ZERO;
    @Transient
    private BigDecimal shipping = BigDecimal.ZERO;
    @Transient
    private BigDecimal total = BigDecimal.ZERO;

    public ShoppingCart() {}
    public ShoppingCart(String customerId) { this.customerId = customerId; this.createdAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public String getCustomerId() { return customerId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { this.items = items; }
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
    public BigDecimal getTax() { return tax; }
    public void setTax(BigDecimal tax) { this.tax = tax; }
    public BigDecimal getDiscount() { return discount; }
    public void setDiscount(BigDecimal discount) { this.discount = discount; }
    public BigDecimal getShipping() { return shipping; }
    public void setShipping(BigDecimal shipping) { this.shipping = shipping; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
}
