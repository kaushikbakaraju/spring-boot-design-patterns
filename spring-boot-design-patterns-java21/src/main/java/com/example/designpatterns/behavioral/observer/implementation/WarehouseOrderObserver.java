package com.example.designpatterns.behavioral.observer.implementation;

import com.example.designpatterns.behavioral.observer.model.ObserverOrder;

public class WarehouseOrderObserver implements OrderObserver {
    @Override
    public void onStatusChange(ObserverOrder order, String oldStatus, String newStatus) {
        if ("CONFIRMED".equals(newStatus) || "PROCESSING".equals(newStatus)) {
            System.out.printf("[WAREHOUSE] Prepare shipment for order %s (%s)%n", order.getOrderId(), order.getProductName());
        }
    }
    @Override
    public String getObserverName() { return "WarehouseObserver"; }
}
