package com.example.designpatterns.structural.flyweight.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "flyweight_products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String sku;
    private BigDecimal price;
    private String categoryCode;

    @Transient
    private String categoryDisplayName;
    @Transient
    private String categoryTaxRate;

    public Product() {}
    public Product(String name, String sku, BigDecimal price, String categoryCode) {
        this.name = name; this.sku = sku; this.price = price; this.categoryCode = categoryCode;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getCategoryCode() { return categoryCode; }
    public void setCategoryCode(String categoryCode) { this.categoryCode = categoryCode; }
    public String getCategoryDisplayName() { return categoryDisplayName; }
    public void setCategoryDisplayName(String categoryDisplayName) { this.categoryDisplayName = categoryDisplayName; }
    public String getCategoryTaxRate() { return categoryTaxRate; }
    public void setCategoryTaxRate(String categoryTaxRate) { this.categoryTaxRate = categoryTaxRate; }
}
