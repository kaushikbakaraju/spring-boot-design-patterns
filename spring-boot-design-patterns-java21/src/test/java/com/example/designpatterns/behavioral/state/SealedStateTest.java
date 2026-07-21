package com.example.designpatterns.behavioral.state;

import com.example.designpatterns.behavioral.state.implementation.SealedOrderState;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SealedStateTest {

    @Test
    void sealedStateFromString() {
        SealedOrderState state = SealedOrderState.fromString("PENDING");
        assertInstanceOf(SealedOrderState.Pending.class, state);
        assertEquals("PENDING", state.stateName());
    }

    @Test
    void validTransitionsWork() {
        SealedOrderState pending = new SealedOrderState.Pending();
        SealedOrderState confirmed = new SealedOrderState.Confirmed();
        assertTrue(pending.canTransitionTo(confirmed));
    }

    @Test
    void invalidTransitionsBlocked() {
        SealedOrderState pending = new SealedOrderState.Pending();
        SealedOrderState shipped = new SealedOrderState.Shipped();
        assertFalse(pending.canTransitionTo(shipped));
    }

    @Test
    void terminalStatesHaveNoTransitions() {
        SealedOrderState delivered = new SealedOrderState.Delivered();
        SealedOrderState cancelled = new SealedOrderState.Cancelled();
        assertFalse(delivered.canTransitionTo(cancelled));
        assertFalse(cancelled.canTransitionTo(delivered));
    }

    @Test
    void patternMatchingSwitchInDescribeTransitions() {
        SealedOrderState state = new SealedOrderState.Shipped();
        String desc = state.describeTransitions();
        assertTrue(desc.contains("DELIVERED"));
    }

    @Test
    void exhaustiveSwitchCoverageForAllStates() {
        String[] states = {"PENDING", "CONFIRMED", "PROCESSING", "SHIPPED", "DELIVERED", "CANCELLED"};
        for (String s : states) {
            SealedOrderState state = SealedOrderState.fromString(s);
            assertNotNull(state.stateName());
            assertNotNull(state.describeTransitions());
        }
    }
}
