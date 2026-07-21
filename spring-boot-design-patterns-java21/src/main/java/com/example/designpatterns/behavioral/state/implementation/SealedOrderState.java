package com.example.designpatterns.behavioral.state.implementation;

/**
 * Java 21: Sealed interface permits only known implementations.
 * The compiler enforces exhaustive switch expressions — no missing cases.
 * In Java 8, this was just an interface without exhaustiveness guarantees.
 */
public sealed interface SealedOrderState permits
        SealedOrderState.Pending,
        SealedOrderState.Confirmed,
        SealedOrderState.Processing,
        SealedOrderState.Shipped,
        SealedOrderState.Delivered,
        SealedOrderState.Cancelled {

    String stateName();
    boolean canTransitionTo(SealedOrderState next);

    record Pending() implements SealedOrderState {
        @Override public String stateName() { return "PENDING"; }
        @Override public boolean canTransitionTo(SealedOrderState next) {
            return next instanceof Confirmed || next instanceof Cancelled;
        }
    }

    record Confirmed() implements SealedOrderState {
        @Override public String stateName() { return "CONFIRMED"; }
        @Override public boolean canTransitionTo(SealedOrderState next) {
            return next instanceof Processing || next instanceof Cancelled;
        }
    }

    record Processing() implements SealedOrderState {
        @Override public String stateName() { return "PROCESSING"; }
        @Override public boolean canTransitionTo(SealedOrderState next) {
            return next instanceof Shipped || next instanceof Cancelled;
        }
    }

    record Shipped() implements SealedOrderState {
        @Override public String stateName() { return "SHIPPED"; }
        @Override public boolean canTransitionTo(SealedOrderState next) {
            return next instanceof Delivered;
        }
    }

    record Delivered() implements SealedOrderState {
        @Override public String stateName() { return "DELIVERED"; }
        @Override public boolean canTransitionTo(SealedOrderState next) { return false; }
    }

    record Cancelled() implements SealedOrderState {
        @Override public String stateName() { return "CANCELLED"; }
        @Override public boolean canTransitionTo(SealedOrderState next) { return false; }
    }

    static SealedOrderState fromString(String stateName) {
        return switch (stateName) {
            case "PENDING"    -> new Pending();
            case "CONFIRMED"  -> new Confirmed();
            case "PROCESSING" -> new Processing();
            case "SHIPPED"    -> new Shipped();
            case "DELIVERED"  -> new Delivered();
            case "CANCELLED"  -> new Cancelled();
            default -> throw new IllegalArgumentException("Unknown state: " + stateName);
        };
    }

    default String describeTransitions() {
        return switch (this) {
            case Pending p    -> "Can transition to: CONFIRMED, CANCELLED";
            case Confirmed c  -> "Can transition to: PROCESSING, CANCELLED";
            case Processing p -> "Can transition to: SHIPPED, CANCELLED";
            case Shipped s    -> "Can transition to: DELIVERED";
            case Delivered d  -> "Terminal state — no transitions allowed";
            case Cancelled c  -> "Terminal state — no transitions allowed";
        };
    }
}
