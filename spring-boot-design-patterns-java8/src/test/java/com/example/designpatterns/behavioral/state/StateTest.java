package com.example.designpatterns.behavioral.state;

import com.example.designpatterns.behavioral.state.implementation.*;
import com.example.designpatterns.behavioral.state.model.LifecycleOrder;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class StateTest {
    @Test
    void pendingOrderCanBeConfirmed() {
        LifecycleOrder order = new LifecycleOrder("Alice", "Laptop", new BigDecimal("999.99"));
        OrderState state = OrderStateFactory.forState("PENDING");
        state.confirm(order);
        assertEquals("CONFIRMED", order.getCurrentState());
    }

    @Test
    void pendingOrderCannotShip() {
        LifecycleOrder order = new LifecycleOrder("Bob", "Phone", new BigDecimal("599.99"));
        OrderState state = OrderStateFactory.forState("PENDING");
        assertThrows(IllegalStateException.class, () -> state.ship(order));
    }

    @Test
    void confirmedOrderCanProcess() {
        LifecycleOrder order = new LifecycleOrder("Carol", "Watch", new BigDecimal("299.99"));
        order.setCurrentState("CONFIRMED");
        OrderState state = OrderStateFactory.forState("CONFIRMED");
        state.process(order);
        assertEquals("PROCESSING", order.getCurrentState());
    }

    @Test
    void shippedOrderCanBeDelivered() {
        LifecycleOrder order = new LifecycleOrder("Dave", "Book", new BigDecimal("29.99"));
        order.setCurrentState("SHIPPED");
        OrderState state = OrderStateFactory.forState("SHIPPED");
        state.deliver(order);
        assertEquals("DELIVERED", order.getCurrentState());
    }

    @Test
    void shippedOrderCannotBeCancelled() {
        LifecycleOrder order = new LifecycleOrder("Eve", "Shoes", new BigDecimal("89.99"));
        order.setCurrentState("SHIPPED");
        OrderState state = OrderStateFactory.forState("SHIPPED");
        assertThrows(IllegalStateException.class, () -> state.cancel(order));
    }
}
