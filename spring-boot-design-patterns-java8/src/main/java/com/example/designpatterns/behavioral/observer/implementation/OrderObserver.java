package com.example.designpatterns.behavioral.observer.implementation;

import com.example.designpatterns.behavioral.observer.model.ObserverOrder;

public interface OrderObserver {
    void onStatusChange(ObserverOrder order, String oldStatus, String newStatus);
    String getObserverName();
}
