package com.example.designpatterns.behavioral.state.implementation;

import com.example.designpatterns.behavioral.state.model.LifecycleOrder;

public interface OrderState {
    void confirm(LifecycleOrder order);
    void process(LifecycleOrder order);
    void ship(LifecycleOrder order);
    void deliver(LifecycleOrder order);
    void cancel(LifecycleOrder order);
    String getStateName();
}
