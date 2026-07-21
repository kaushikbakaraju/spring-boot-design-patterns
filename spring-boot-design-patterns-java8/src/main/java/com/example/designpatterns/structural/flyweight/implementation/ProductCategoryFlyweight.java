package com.example.designpatterns.structural.flyweight.implementation;

public class ProductCategoryFlyweight {
    private final String categoryCode;
    private final String displayName;
    private final String iconUrl;
    private final String taxRate;
    private final String description;

    public ProductCategoryFlyweight(String categoryCode, String displayName, String iconUrl, String taxRate, String description) {
        this.categoryCode = categoryCode; this.displayName = displayName; this.iconUrl = iconUrl;
        this.taxRate = taxRate; this.description = description;
    }

    public String getCategoryCode() { return categoryCode; }
    public String getDisplayName() { return displayName; }
    public String getIconUrl() { return iconUrl; }
    public String getTaxRate() { return taxRate; }
    public String getDescription() { return description; }
}
