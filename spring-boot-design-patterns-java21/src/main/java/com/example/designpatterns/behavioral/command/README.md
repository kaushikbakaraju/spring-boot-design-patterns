# Command Pattern

## Intent
Encapsulate a request as an object, thereby letting you parameterise clients with different requests, queue or log requests, and support undoable operations.

## Business Domain
**Task Management** — task operations (complete, assign) are encapsulated as command objects. Each command stores enough state to execute and undo itself, enabling a full undo history.

## Structure

```
TaskCommand (interface)
  execute() → CommandHistory
  undo()    → CommandHistory

CompleteTaskCommand  — stores previousStatus for undo
AssignTaskCommand    — stores previousAssignee for undo

TaskCommandService
  history: Stack<TaskCommand>   ← LIFO undo stack
```

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/command/tasks` | Create a task |
| `GET` | `/api/command/tasks` | List tasks |
| `POST` | `/api/command/tasks/{id}/complete` | Execute CompleteTaskCommand |
| `POST` | `/api/command/tasks/{id}/assign` | Execute AssignTaskCommand |
| `POST` | `/api/command/tasks/undo` | Undo last command |
| `GET` | `/api/command/tasks/history` | View command history |

## Key Points
- Commands are first-class objects — they can be stored, queued, serialised, or replayed.
- Undo is symmetric: each command stores the previous state it replaces.
- The invoker (`TaskCommandService`) does not know what the command does — it just calls `execute()`.

## Java 8 vs Java 21
No structural difference.
