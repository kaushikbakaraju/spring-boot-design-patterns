# Strategy Pattern

## Intent
Define a family of algorithms, encapsulate each one, and make them interchangeable. Strategy lets the algorithm vary independently from clients that use it.

## Business Domain
**Discount Strategies** — a sales system supports multiple pricing strategies that can be applied to the same order. Strategy eliminates if-else chains and makes adding new pricing rules a non-breaking change.

## Implementations

| Strategy | Logic |
|----------|-------|
| `FlatDiscountStrategy` | Subtract a fixed dollar amount |
| `PercentageDiscountStrategy` | Subtract a percentage of price |
| `LoyaltyDiscountStrategy` | Tiered: Bronze 5%, Silver 10%, Gold 15%, Platinum 20% |
| `SmartDiscountStrategy` *(Java 21)* | Dispatch on config type using pattern matching `instanceof` |

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/strategy/orders` | Create an order with chosen strategy |
| `GET` | `/api/strategy/orders` | List orders with applied discounts |
| `GET` | `/api/strategy/orders/{id}` | Get single order |
| `GET` | `/api/strategy/strategies` | List available strategy names |

## Key Points
- The service selects a strategy based on the request; the order object just calls `strategy.apply(price, quantity)`.
- Strategies are interchangeable — same interface, different algorithms.
- Avoids the open/closed violation of adding new `if` branches for new pricing rules.

## Java 8 vs Java 21
- Java 21 adds `SmartDiscountStrategy` which uses pattern matching `instanceof` to dispatch on the runtime type of a configuration object (`BigDecimal` → flat, `Integer` → percentage, `String` → promo code). This replaces a chain of `if (config instanceof X)` casts with cleaner, binding-aware checks.
