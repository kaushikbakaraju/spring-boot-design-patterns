package com.example.designpatterns.behavioral.observer.implementation;

import com.example.designpatterns.behavioral.observer.model.ObserverOrder;

public class EmailOrderObserver implements OrderObserver {
    @Override
    public void onStatusChange(ObserverOrder order, String oldStatus, String newStatus) {
        System.out.printf("[EMAIL] Order %s status changed: %s -> %s | Customer: %s%n",
                order.getOrderId(), oldStatus, newStatus, order.getCustomerEmail());
    }
    @Override
    public String getObserverName() { return "EmailObserver"; }
}
