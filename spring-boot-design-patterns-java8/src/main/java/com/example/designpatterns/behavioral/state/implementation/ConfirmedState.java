package com.example.designpatterns.behavioral.state.implementation;

import com.example.designpatterns.behavioral.state.model.LifecycleOrder;

public class ConfirmedState implements OrderState {
    @Override public void confirm(LifecycleOrder o) { throw new IllegalStateException("Already confirmed"); }
    @Override public void process(LifecycleOrder o) { o.setCurrentState("PROCESSING"); }
    @Override public void ship(LifecycleOrder o) { throw new IllegalStateException("Must process before shipping"); }
    @Override public void deliver(LifecycleOrder o) { throw new IllegalStateException("Must ship first"); }
    @Override public void cancel(LifecycleOrder o) { o.setCurrentState("CANCELLED"); }
    @Override public String getStateName() { return "CONFIRMED"; }
}
