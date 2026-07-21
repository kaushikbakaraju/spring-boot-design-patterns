# Composite Pattern

## Intent
Compose objects into tree structures to represent part-whole hierarchies. Lets clients treat individual objects and compositions of objects uniformly.

## Business Domain
**Organisation Hierarchy** — departments and sub-departments form a tree. Every node (leaf or branch) reports headcount via the same interface, whether it is a single team or an entire division.

## Structure

```
OrgUnit (leaf & composite)
  ├─ id, name, headcount, parentId (JPA persisted)
  └─ @Transient children (built in service layer)
      getTotalHeadcount() — recursively sums children
```

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/composite/org` | Create an org unit (optionally with parentId) |
| `GET` | `/api/composite/org` | Flat list of all units |
| `GET` | `/api/composite/org/hierarchy` | Full tree (root with nested children) |
| `GET` | `/api/composite/org/{id}/headcount` | Total headcount for a subtree |

## Key Points
- Client code calls `getTotalHeadcount()` without knowing whether the node is a leaf or a branch.
- The tree is built from a flat DB table using a parent-id relation and an in-memory map for O(n) construction.
- Composite pattern is natural for any recursive structure: menus, file systems, bill of materials.

## Java 8 vs Java 21
No structural difference.
