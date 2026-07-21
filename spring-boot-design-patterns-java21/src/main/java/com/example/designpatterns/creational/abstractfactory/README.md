# Abstract Factory Pattern

## Intent
Provide an interface for creating families of related or dependent objects without specifying their concrete classes.

## Business Domain
**Regional Notification Components** — different regions require different email/SMS implementations (US vs EU) due to compliance rules, character limits, and formatting conventions.

## Implementations

| Factory | Products |
|---------|---------|
| `UsNotificationFactory` | `UsEmailComponent`, `UsSmsComponent` |
| `EuNotificationFactory` | `EuEmailComponent`, `EuSmsComponent` |

The static `RegionalNotificationFactory.forRegion(String)` selects the correct factory at runtime.

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/abstract-factory/notifications/send` | Send a notification (body: `{region, recipientEmail, recipientPhone, subject, message}`) |
| `GET` | `/api/abstract-factory/notifications` | List notification logs |
| `GET` | `/api/abstract-factory/notifications/region/{region}` | Filter by region (US/EU) |

## Persistence
`NotificationLog` → H2 (stores region, channel, recipient, status, timestamp).

## Key Points
- Client code only talks to `RegionalNotificationFactory` — it never imports a US or EU concrete class.
- Adding a new region (e.g., APAC) only requires a new factory + component pair; no client changes.
- Abstract factory vs Factory Method: abstract factory creates a *family* of related objects; factory method creates one object.

## Java 8 vs Java 21
No behavioural difference. Java 21 uses records for inner component result DTOs.
