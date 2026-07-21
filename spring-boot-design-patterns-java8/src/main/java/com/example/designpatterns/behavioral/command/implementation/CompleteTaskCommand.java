package com.example.designpatterns.behavioral.command.implementation;

import com.example.designpatterns.behavioral.command.dao.TaskRepository;
import com.example.designpatterns.behavioral.command.model.CommandHistory;
import com.example.designpatterns.behavioral.command.model.Task;

public class CompleteTaskCommand implements TaskCommand {
    private final Task task;
    private final TaskRepository repository;
    private String previousStatus;

    public CompleteTaskCommand(Task task, TaskRepository repository) {
        this.task = task; this.repository = repository;
    }

    @Override
    public CommandHistory execute() {
        previousStatus = task.getStatus();
        task.setStatus("DONE");
        repository.save(task);
        return new CommandHistory(task.getId(), "COMPLETE", previousStatus, "DONE", "system");
    }

    @Override
    public CommandHistory undo() {
        task.setStatus(previousStatus != null ? previousStatus : "TODO");
        repository.save(task);
        return new CommandHistory(task.getId(), "UNDO_COMPLETE", "DONE", task.getStatus(), "system");
    }

    @Override
    public String getCommandType() { return "COMPLETE"; }
}
