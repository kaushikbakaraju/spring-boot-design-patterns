# Mediator Pattern

## Intent
Define an object that encapsulates how a set of objects interact. Promotes loose coupling by keeping objects from referring to each other explicitly.

## Business Domain
**Chat Room** — users communicate through a mediator (chat room) rather than directly. The mediator logs all messages and broadcasts to all participants, preventing the O(n²) coupling of direct peer-to-peer messaging.

## Structure

```
ChatMediator (interface)
  ChatRoomMediator — persists ChatMessage, broadcasts to participants

ChatParticipant
  send(message, mediator)   ← uses mediator, not direct reference
```

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/mediator/rooms` | Create a chat room |
| `POST` | `/api/mediator/rooms/{id}/participants` | Join a room |
| `POST` | `/api/mediator/rooms/{id}/messages` | Send a message via mediator |
| `GET` | `/api/mediator/rooms/{id}/messages` | Read room history |
| `GET` | `/api/mediator/rooms/{id}/participants` | List participants |

## Key Points
- Participants never hold references to each other — only to the mediator.
- Adding a new participant does not change existing participant code.
- All communication is logged through the mediator, giving a single audit trail.

## Java 8 vs Java 21
No structural difference.
