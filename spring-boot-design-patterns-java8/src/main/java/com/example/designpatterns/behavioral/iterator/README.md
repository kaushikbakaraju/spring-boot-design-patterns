# Iterator Pattern

## Intent
Provide a way to access elements of an aggregate object sequentially without exposing its underlying representation.

## Business Domain
**Product Catalogue** — large catalogues need paginated access, category filtering, and bidirectional navigation. Custom iterators provide these capabilities behind a uniform interface.

## Implementations

| Iterator | Description |
|----------|-------------|
| `CatalogIterator` | Interface — extends `Iterator<CatalogProduct>` + `hasPrevious()`, `totalPages()`, `currentPage()` |
| `PagedCatalogIterator` | Spring Data `Page<T>` backed paging iterator |
| `CategoryFilterIterator` | Filters on construction, then iterates matching items |

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/iterator/products` | Add a product |
| `GET` | `/api/iterator/products` | List (paged): `?page=0&size=10` |
| `GET` | `/api/iterator/products/category/{cat}` | Filter by category |
| `GET` | `/api/iterator/products/page/{page}` | Get specific page |

## Key Points
- `CatalogIterator` extends `java.util.Iterator` — works with any Java iterator-aware code.
- `CategoryFilterIterator` pre-loads matching items; `PagedCatalogIterator` issues DB queries per page.
- Iterator abstracts paging strategy from the controller — swapping from in-memory to DB-backed requires no controller changes.

## Java 8 vs Java 21
No structural difference.
