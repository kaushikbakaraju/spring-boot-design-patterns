package com.example.designpatterns.creational.abstractfactory.implementation;

/**
 * Abstract Factory — declares the factory interface for creating families of products.
 * Each factory produces components suited to a specific region.
 */
public interface RegionalNotificationFactory {
    NotificationComponent createEmailComponent();
    NotificationComponent createSmsComponent();
    String getRegion();

    static RegionalNotificationFactory forRegion(String region) {
        switch (region.toUpperCase()) {
            case "US": return new UsNotificationFactory();
            case "EU": return new EuNotificationFactory();
            default:   throw new IllegalArgumentException("No factory for region: " + region);
        }
    }
}
