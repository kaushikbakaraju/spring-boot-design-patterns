# Observer Pattern

## Intent
Define a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.

## Business Domain
**Order Status Notifications** — when an order status changes, multiple subsystems react: email service, SMS service, and warehouse system. Observers decouple the publisher from these reactions.

## Structure

```
OrderObserver (interface)
  onStatusChange(order, newStatus)

OrderStatusPublisher (subject)
  observers: List<OrderObserver>
  updateStatus(orderId, newStatus)
    → saves OrderEvent to H2
    → notifies all observers

EmailOrderObserver
SmsOrderObserver
WarehouseOrderObserver
```

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/observer/orders` | Create an order |
| `PUT` | `/api/observer/orders/{id}/status` | Update status (triggers observers) |
| `GET` | `/api/observer/orders` | List orders |
| `GET` | `/api/observer/orders/events` | View all status-change events |
| `GET` | `/api/observer/orders/observers` | List registered observers |

## Key Points
- Publisher does not know what observers *do* — it just calls `onStatusChange()`.
- Observers are registered at startup via `@PostConstruct`.
- `OrderEvent` records every status change for audit — observers additionally react in real time.
- Spring's `ApplicationEvent` system is the framework-level implementation of this pattern.

## Java 8 vs Java 21
No structural difference.
