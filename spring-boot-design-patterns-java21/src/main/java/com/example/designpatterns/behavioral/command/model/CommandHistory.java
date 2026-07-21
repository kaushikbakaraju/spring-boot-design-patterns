package com.example.designpatterns.behavioral.command.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "command_history")
public class CommandHistory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long taskId;
    private String commandType;
    private String previousState;
    private String newState;
    private String executedBy;
    private LocalDateTime executedAt;

    public CommandHistory() {}
    public CommandHistory(Long taskId, String commandType, String previousState, String newState, String executedBy) {
        this.taskId = taskId; this.commandType = commandType; this.previousState = previousState;
        this.newState = newState; this.executedBy = executedBy; this.executedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getTaskId() { return taskId; }
    public String getCommandType() { return commandType; }
    public String getPreviousState() { return previousState; }
    public String getNewState() { return newState; }
    public String getExecutedBy() { return executedBy; }
    public LocalDateTime getExecutedAt() { return executedAt; }
}
