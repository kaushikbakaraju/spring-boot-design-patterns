# Chain of Responsibility Pattern

## Intent
Avoid coupling the sender of a request to its receiver by giving more than one object a chance to handle the request. Chain the receiving objects and pass the request along the chain until one handles it.

## Business Domain
**Purchase Approval Workflow** — purchase requests are approved by the lowest-authority handler capable of covering the amount. Requests above all thresholds are escalated to the board.

## Chain Structure

```
ManagerHandler ($0 – $1,000)
  → DirectorHandler ($1,001 – $10,000)
      → VpHandler ($10,001 – $50,000)
          → [REQUIRES_BOARD] (> $50,000)
```

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/chain/approvals` | Submit purchase for approval |
| `GET` | `/api/chain/approvals` | List all approval records |
| `GET` | `/api/chain/approvals/{id}` | Get single approval |

## Request Body
```json
{ "requesterName": "Bob", "department": "Engineering", "amount": 7500.00, "description": "Server hardware" }
```

## Key Points
- Each handler only knows about the next handler, not the full chain.
- Chain is assembled in `ApprovalService` using the fluent `setNext()` → returns `ApprovalHandler`.
- Adding a new authority level requires only a new handler class and one line of chain assembly.

## Java 8 vs Java 21
No structural difference.
