package com.example.designpatterns.behavioral.state.implementation;

public class OrderStateFactory {
    public static OrderState forState(String stateName) {
        switch (stateName) {
            case "PENDING":    return new PendingState();
            case "CONFIRMED":  return new ConfirmedState();
            case "PROCESSING": return new ProcessingState();
            case "SHIPPED":    return new ShippedState();
            default: throw new IllegalArgumentException("Unknown state: " + stateName);
        }
    }
}
