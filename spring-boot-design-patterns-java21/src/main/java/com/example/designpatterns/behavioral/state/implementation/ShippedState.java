package com.example.designpatterns.behavioral.state.implementation;

import com.example.designpatterns.behavioral.state.model.LifecycleOrder;

public class ShippedState implements OrderState {
    @Override public void confirm(LifecycleOrder o) { throw new IllegalStateException("Already confirmed"); }
    @Override public void process(LifecycleOrder o) { throw new IllegalStateException("Already processed"); }
    @Override public void ship(LifecycleOrder o) { throw new IllegalStateException("Already shipped"); }
    @Override public void deliver(LifecycleOrder o) { o.setCurrentState("DELIVERED"); }
    @Override public void cancel(LifecycleOrder o) { throw new IllegalStateException("Cannot cancel shipped order"); }
    @Override public String getStateName() { return "SHIPPED"; }
}
