# Builder Pattern

## Intent
Separate the construction of a complex object from its representation so that the same construction process can create different representations.

## Business Domain
**Customer Orders** — orders have mandatory fields (customer name/email) and many optional fields (shipping address, gift wrapping, special instructions, line items). A constructor with 10 parameters is error-prone; a builder makes it readable and enforces invariants at build time.

## Implementations

| Class | Role |
|-------|------|
| `CustomerOrderBuilder` | Fluent builder with validation in `build()` |
| `CustomerOrder` | JPA entity (the product) |

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/builder/orders` | Create order (full builder exercised internally) |
| `GET` | `/api/builder/orders` | List all orders |
| `GET` | `/api/builder/orders/{id}` | Get single order |

## Request Body Example
```json
{
  "customerName": "Alice Smith",
  "customerEmail": "alice@example.com",
  "shippingAddress": "123 Main St, Springfield",
  "items": ["Widget A", "Gadget B"],
  "giftWrapping": true,
  "specialInstructions": "Leave at door"
}
```

## Validation Rules (enforced in `build()`)
- `customerName` and `customerEmail` are mandatory (set in constructor).
- `shippingAddress` must be provided before `build()`.
- At least one item must be added.

## Key Points
- Builder prevents telescoping constructors and null-parameter abuse.
- `build()` is the single validation point — no partial objects escape.
- Fluent API returns `this` from every setter for chaining.

## Java 8 vs Java 21
No structural difference. Java 21 can use records for simple response DTOs.
