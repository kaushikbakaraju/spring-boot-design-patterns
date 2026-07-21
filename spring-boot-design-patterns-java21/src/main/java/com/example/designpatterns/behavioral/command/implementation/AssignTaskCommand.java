package com.example.designpatterns.behavioral.command.implementation;

import com.example.designpatterns.behavioral.command.dao.TaskRepository;
import com.example.designpatterns.behavioral.command.model.CommandHistory;
import com.example.designpatterns.behavioral.command.model.Task;

public class AssignTaskCommand implements TaskCommand {
    private final Task task;
    private final String newAssignee;
    private final TaskRepository repository;
    private String previousAssignee;

    public AssignTaskCommand(Task task, String newAssignee, TaskRepository repository) {
        this.task = task; this.newAssignee = newAssignee; this.repository = repository;
    }

    @Override
    public CommandHistory execute() {
        previousAssignee = task.getAssignee();
        task.setAssignee(newAssignee);
        repository.save(task);
        return new CommandHistory(task.getId(), "ASSIGN", previousAssignee, newAssignee, "system");
    }

    @Override
    public CommandHistory undo() {
        task.setAssignee(previousAssignee);
        repository.save(task);
        return new CommandHistory(task.getId(), "UNDO_ASSIGN", newAssignee, previousAssignee, "system");
    }

    @Override
    public String getCommandType() { return "ASSIGN"; }
}
