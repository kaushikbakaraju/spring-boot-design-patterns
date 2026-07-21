# Bridge Pattern

## Intent
Decouple an abstraction from its implementation so that the two can vary independently.

## Business Domain
**Notifications** — two notification *types* (Alert, Promo) must work across two *channels* (Email, SMS). Without bridge, you need 4 classes hardwiring type+channel. With bridge, you need 2+2 classes that compose at runtime.

## Structure

```
Abstraction          Implementor
──────────           ──────────
Notification         MessageSender
  AlertNotification    EmailSender
  PromoNotification    SmsSender
```

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/bridge/notifications/send` | Send notification (body: `{type: ALERT|PROMO, channel: EMAIL|SMS, recipient, message}`) |
| `GET` | `/api/bridge/notifications` | List sent notifications |

## Key Points
- Adding a new notification type (e.g., Reminder) requires only one new `Notification` subclass.
- Adding a new channel (e.g., Push) requires only one new `MessageSender` implementation.
- Neither axis of change affects the other — they vary independently.
- Both `AlertNotification(new EmailSender())` and `AlertNotification(new SmsSender())` are the **same abstraction class** with different implementors.

## Java 8 vs Java 21
No structural difference.
