package com.example.designpatterns.behavioral.observer.implementation;

import com.example.designpatterns.behavioral.observer.model.ObserverOrder;

public class SmsOrderObserver implements OrderObserver {
    @Override
    public void onStatusChange(ObserverOrder order, String oldStatus, String newStatus) {
        System.out.printf("[SMS] To: %s | Order %s is now %s%n",
                order.getCustomerPhone(), order.getOrderId(), newStatus);
    }
    @Override
    public String getObserverName() { return "SmsObserver"; }
}
