# Decorator Pattern

## Intent
Attach additional responsibilities to an object dynamically. Decorators provide a flexible alternative to subclassing for extending functionality.

## Business Domain
**Price Calculation** — a base price can be augmented with discounts, taxes, and shipping fees in any combination. Decorator lets you stack transformations without a combinatorial explosion of subclasses.

## Structure

```
PriceCalculator (interface)
  BasePriceCalculator
  PriceDecorator (abstract, wraps PriceCalculator)
    DiscountDecorator   — subtracts percentage discount
    TaxDecorator        — adds percentage tax
    ShippingDecorator   — adds flat shipping fee
```

## Stacking Example
```java
new ShippingDecorator(
  new TaxDecorator(
    new DiscountDecorator(new BasePriceCalculator(100.00), 0.10),  // −10%
  0.08),   // +8% tax on discounted price
9.99)      // +$9.99 shipping
```

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/decorator/price/calculate` | Calculate price with selected decorators |

Request body: `{basePrice, discountPct, taxPct, shippingFee}` — omit any field to skip that decorator.

## Key Points
- Each decorator adds one concern; they are freely composable.
- Order matters: applying discount before tax is different from tax before discount.
- Decorators implement the same interface as the component they wrap — transparent to callers.

## Java 8 vs Java 21
No structural difference.
