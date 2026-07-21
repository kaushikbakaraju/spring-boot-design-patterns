# Facade Pattern

## Intent
Provide a simplified interface to a complex subsystem.

## Business Domain
**E-commerce Checkout** — placing an order involves inventory checking, payment processing, order recording, and notification sending. The facade exposes a single `checkout()` method; callers don't know about the four subsystems.

## Subsystems

| Subsystem | Responsibility |
|-----------|---------------|
| `InventorySubsystem` | Checks stock availability |
| `PaymentSubsystem` | Processes card charge |
| `OrderSubsystem` | Persists the order record |
| `NotificationSubsystem` | Sends confirmation email |

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/facade/checkout` | Run full checkout flow |
| `GET` | `/api/facade/checkout/inventory` | View current inventory (in-memory) |

## Persistence
`OrderSubsystem` persists orders to H2. Inventory is in-memory (a map of SKU → quantity) — this is intentional since it demonstrates the facade, not inventory management.

## Key Points
- `CheckoutFacade.checkout()` is the only entry point the controller needs.
- Each subsystem can be tested, replaced, or evolved independently.
- Facade is not a god object — it delegates, it doesn't implement.

## Java 8 vs Java 21
No structural difference.
