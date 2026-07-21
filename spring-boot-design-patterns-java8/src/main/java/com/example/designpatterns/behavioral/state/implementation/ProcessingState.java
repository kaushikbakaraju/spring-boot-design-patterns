package com.example.designpatterns.behavioral.state.implementation;

import com.example.designpatterns.behavioral.state.model.LifecycleOrder;

public class ProcessingState implements OrderState {
    @Override public void confirm(LifecycleOrder o) { throw new IllegalStateException("Already confirmed"); }
    @Override public void process(LifecycleOrder o) { throw new IllegalStateException("Already processing"); }
    @Override public void ship(LifecycleOrder o) { o.setCurrentState("SHIPPED"); }
    @Override public void deliver(LifecycleOrder o) { throw new IllegalStateException("Must ship first"); }
    @Override public void cancel(LifecycleOrder o) { o.setCurrentState("CANCELLED"); }
    @Override public String getStateName() { return "PROCESSING"; }
}
