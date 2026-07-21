# Prototype Pattern

## Intent
Specify the kinds of objects to create using a prototypical instance, and create new objects by copying this prototype.

## Business Domain
**Document Templates** — users create reusable document templates. When they need a new document based on a template, the system clones it rather than constructing from scratch, preserving formatting rules, metadata, and tags while assigning a new identity.

## Implementations

| Class | Role |
|-------|------|
| `DocumentTemplate` | Prototype — implements `Cloneable` with deep copy |
| `DocumentTemplateService` | Orchestrates clone + persist |

## Deep Copy Details
`clone()` sets `id = null`, `isTemplate = false`, records `clonedFromId`, and creates new `ArrayList` and `HashMap` instances for `tags` and `metadata` to ensure independence.

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/prototype/templates` | Create a new template |
| `GET` | `/api/prototype/templates` | List all templates |
| `GET` | `/api/prototype/templates/{id}` | Get a template |
| `POST` | `/api/prototype/templates/{id}/clone` | Clone template into a new document |
| `GET` | `/api/prototype/documents` | List cloned documents |

## Persistence
`DocumentTemplate` → H2 (single table for both templates and cloned documents, distinguished by `isTemplate` flag).

## Key Points
- Cloning is cheaper than re-initialising when construction is expensive.
- Deep copy ensures mutations to the clone don't affect the prototype.
- `clonedFromId` maintains provenance for audit purposes.

## Java 8 vs Java 21
No structural difference.
