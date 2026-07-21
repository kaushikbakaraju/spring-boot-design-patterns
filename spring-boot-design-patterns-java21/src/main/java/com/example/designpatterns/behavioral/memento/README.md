# Memento Pattern

## Intent
Without violating encapsulation, capture and externalise an object's internal state so the object can be restored to this state later.

## Business Domain
**Document Editor** — users edit documents and need version history with the ability to restore any past version. Mementos capture snapshots without exposing the document's internals.

## Structure

```
EditorDocument (originator)
  createSnapshot()   → EditorSnapshot (memento)
  restore(snapshot)  ← restores content from snapshot

EditorSnapshot (memento)
  immutable: id, documentId, content, savedAt, label

DocumentHistoryService (caretaker)
  manages snapshot lifecycle
```

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/memento/documents` | Create a document |
| `PUT` | `/api/memento/documents/{id}` | Edit document content |
| `POST` | `/api/memento/documents/{id}/snapshots` | Save current state as snapshot |
| `GET` | `/api/memento/documents/{id}/snapshots` | List all snapshots |
| `POST` | `/api/memento/documents/{id}/restore/{snapshotId}` | Restore to a snapshot |

## Key Points
- Originator (`EditorDocument`) creates and restores from its own mementos.
- Caretaker (`DocumentHistoryService`) stores mementos but never inspects their content.
- Encapsulation is preserved — the snapshot content is opaque to the caretaker.

## Java 8 vs Java 21
No structural difference.
