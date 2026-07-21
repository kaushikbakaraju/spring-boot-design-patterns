# State Pattern

## Intent
Allow an object to alter its behaviour when its internal state changes. The object will appear to change its class.

## Business Domain
**Order Lifecycle** — an order transitions through a strict lifecycle (PENDING → CONFIRMED → PROCESSING → SHIPPED → DELIVERED). Invalid transitions throw exceptions. Each state knows which transitions are legal.

## Valid Transitions

```
PENDING → CONFIRMED | CANCELLED
CONFIRMED → PROCESSING | CANCELLED
PROCESSING → SHIPPED
SHIPPED → DELIVERED
```

## Implementations

| Variant | Description |
|---------|-------------|
| `OrderState` interface + concrete classes | Classic OO state pattern |
| `SealedOrderState` *(Java 21 only)* | Sealed interface with record implementations; exhaustive switch |

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/state/orders` | Create order (PENDING) |
| `POST` | `/api/state/orders/{id}/confirm` | Transition to CONFIRMED |
| `POST` | `/api/state/orders/{id}/process` | Transition to PROCESSING |
| `POST` | `/api/state/orders/{id}/ship` | Transition to SHIPPED |
| `POST` | `/api/state/orders/{id}/deliver` | Transition to DELIVERED |
| `POST` | `/api/state/orders/{id}/cancel` | Cancel (if allowed) |
| `GET` | `/api/state/orders` | List orders |

## Key Points
- State objects replace conditional logic — no `if (status.equals("PENDING")) { ... }` sprawl.
- Invalid transitions throw `IllegalStateException` with a descriptive message.
- `OrderStateFactory.forState(String)` reconstructs state objects from the DB-persisted string.

## Java 8 vs Java 21
- Java 21 adds `SealedOrderState` — a sealed interface where each state is a record. The compiler enforces exhaustive `switch` expressions, eliminating the need for a default branch and making missed transitions a compile-time error.
