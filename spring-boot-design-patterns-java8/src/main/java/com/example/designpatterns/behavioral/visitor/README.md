# Visitor Pattern

## Intent
Represent an operation to be performed on elements of an object structure. Visitor lets you define a new operation without changing the classes of the elements on which it operates.

## Business Domain
**Shopping Cart Calculations** — a cart contains items of different types. Visitors traverse the cart and compute totals for tax, discounts, and shipping without modifying `CartItem` or `ShoppingCart`.

## Visitors

| Visitor | Logic |
|---------|-------|
| `TaxVisitor` | 8% on ELECTRONICS, 0% on FOOD/BOOKS |
| `DiscountVisitor` | 10% off items with quantity ≥ 3 |
| `ShippingVisitor` | Free if cart subtotal > $100, else $9.99 |

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/visitor/carts` | Create a cart |
| `POST` | `/api/visitor/carts/{id}/items` | Add an item |
| `GET` | `/api/visitor/carts/{id}/tax` | Apply TaxVisitor and show breakdown |
| `GET` | `/api/visitor/carts/{id}/discount` | Apply DiscountVisitor and show savings |
| `GET` | `/api/visitor/carts/{id}/shipping` | Apply ShippingVisitor |
| `GET` | `/api/visitor/carts/{id}/summary` | Apply all visitors, show full summary |

## Key Points
- New calculations (e.g., loyalty points) require only a new visitor class — cart item classes unchanged.
- `CartItem.accept(visitor)` calls back into `visitor.visit(this)` — classic double dispatch.
- Visitor is most valuable when the element hierarchy is stable but operations on it frequently change.

## Java 8 vs Java 21
No structural difference.
