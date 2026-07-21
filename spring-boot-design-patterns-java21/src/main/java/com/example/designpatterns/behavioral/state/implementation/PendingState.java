package com.example.designpatterns.behavioral.state.implementation;

import com.example.designpatterns.behavioral.state.model.LifecycleOrder;

public class PendingState implements OrderState {
    @Override public void confirm(LifecycleOrder o) { o.setCurrentState("CONFIRMED"); }
    @Override public void process(LifecycleOrder o) { throw new IllegalStateException("Must confirm before processing"); }
    @Override public void ship(LifecycleOrder o) { throw new IllegalStateException("Must confirm and process first"); }
    @Override public void deliver(LifecycleOrder o) { throw new IllegalStateException("Must ship first"); }
    @Override public void cancel(LifecycleOrder o) { o.setCurrentState("CANCELLED"); }
    @Override public String getStateName() { return "PENDING"; }
}
