package com.example.designpatterns.creational.factorymethod.implementation;

/**
 * Factory Method — the creator decides which concrete product to instantiate.
 * Callers depend only on ShippingProvider, not on concrete classes.
 */
public class ShippingProviderFactory {

    public static ShippingProvider create(String providerType) {
        if (providerType == null) {
            throw new IllegalArgumentException("Provider type must not be null");
        }
        switch (providerType.toUpperCase()) {
            case "FEDEX": return new FedExProvider();
            case "UPS":   return new UpsProvider();
            case "DHL":   return new DhlProvider();
            default:      throw new IllegalArgumentException("Unknown provider: " + providerType);
        }
    }
}
