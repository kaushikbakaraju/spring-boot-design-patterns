# Proxy Pattern

## Intent
Provide a surrogate or placeholder for another object to control access to it.

## Business Domain
**Report Access Control** — a protection proxy sits in front of the real report service and enforces role-based access. Callers with insufficient roles see filtered results or receive an `AccessDeniedException`.

## Role Hierarchy
`VIEWER < ANALYST < MANAGER < ADMIN`

## Implementations

| Class | Role |
|-------|------|
| `ReportService` | Real subject — no security logic |
| `ReportServiceProxy` | Protection proxy — role checks, then delegates |

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/api/proxy/reports?role={role}` | List reports visible to role |
| `GET` | `/api/proxy/reports/{id}?role={role}` | Get single report (throws 403 if insufficient) |
| `POST` | `/api/proxy/reports` | Create a report (requires MANAGER+ role header) |

## Key Points
- The proxy and real subject share the same `ReportRepository` interface.
- `findAll()` filters the result set; `findById()` throws `AccessDeniedException` on denial.
- Other proxy types: virtual proxy (lazy init), remote proxy (RPC), caching proxy.

## Java 8 vs Java 21
No structural difference.
