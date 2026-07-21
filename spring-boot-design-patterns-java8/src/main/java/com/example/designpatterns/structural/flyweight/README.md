# Flyweight Pattern

## Intent
Use sharing to support a large number of fine-grained objects efficiently by extracting intrinsic (shared) state from extrinsic (unique) state.

## Business Domain
**Product Categories** — a catalogue may contain thousands of products, but only a handful of categories exist. Instead of each product holding a full category object, they share flyweight category instances from a factory pool.

## Structure

```
ProductCategoryFactory
  pool: HashMap<String, ProductCategoryFlyweight>   ← intrinsic state (name, description, taxRate)

ProductCatalogueItem                                ← holds extrinsic state (sku, price, stock)
  categoryKey → looked up from factory at render time
```

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/api/flyweight/categories` | List all flyweight category instances |
| `POST` | `/api/flyweight/products` | Add a catalogue product |
| `GET` | `/api/flyweight/products` | List products (category resolved from pool) |
| `GET` | `/api/flyweight/pool/stats` | Pool size + instance identity stats |

## Key Points
- `ProductCategoryFactory.getCategory(key)` always returns the **same instance** for a given key — verified by `assertSame` in tests.
- Flyweight reduces memory when many objects share the same intrinsic data.
- The pool is populated at startup with 5 predefined categories.

## Java 8 vs Java 21
No structural difference.
