package com.example.designpatterns.behavioral.command.service;

import com.example.designpatterns.behavioral.command.dao.CommandHistoryRepository;
import com.example.designpatterns.behavioral.command.dao.TaskRepository;
import com.example.designpatterns.behavioral.command.implementation.*;
import com.example.designpatterns.behavioral.command.model.CommandHistory;
import com.example.designpatterns.behavioral.command.model.Task;
import com.example.designpatterns.common.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.Stack;

@Service
public class TaskCommandService {
    private final TaskRepository taskRepo;
    private final CommandHistoryRepository historyRepo;
    private final Stack<TaskCommand> commandHistory = new Stack<>();

    public TaskCommandService(TaskRepository taskRepo, CommandHistoryRepository historyRepo) {
        this.taskRepo = taskRepo; this.historyRepo = historyRepo;
    }

    @PostConstruct
    public void seed() {
        if (taskRepo.count() == 0) {
            taskRepo.save(new Task("Implement login page", "Build UI for user login", "HIGH", "Alice"));
            taskRepo.save(new Task("Write unit tests", "Cover all service classes", "MEDIUM", "Bob"));
            taskRepo.save(new Task("Update API docs", "Document new endpoints", "LOW", "Carol"));
        }
    }

    @Transactional
    public Task createTask(Task task) { return taskRepo.save(task); }

    @Transactional
    public CommandHistory completeTask(Long taskId) {
        Task task = taskRepo.findById(taskId).orElseThrow(() -> new NotFoundException("Task not found: " + taskId));
        CompleteTaskCommand cmd = new CompleteTaskCommand(task, taskRepo);
        CommandHistory history = cmd.execute();
        commandHistory.push(cmd);
        return historyRepo.save(history);
    }

    @Transactional
    public CommandHistory assignTask(Long taskId, String assignee) {
        Task task = taskRepo.findById(taskId).orElseThrow(() -> new NotFoundException("Task not found: " + taskId));
        AssignTaskCommand cmd = new AssignTaskCommand(task, assignee, taskRepo);
        CommandHistory history = cmd.execute();
        commandHistory.push(cmd);
        return historyRepo.save(history);
    }

    @Transactional
    public CommandHistory undoLastCommand() {
        if (commandHistory.isEmpty()) throw new IllegalStateException("No commands to undo");
        TaskCommand last = commandHistory.pop();
        CommandHistory history = last.undo();
        return historyRepo.save(history);
    }

    public List<Task> findAll() { return taskRepo.findAll(); }
    public List<CommandHistory> getHistory(Long taskId) { return historyRepo.findByTaskIdOrderByExecutedAtDesc(taskId); }
    public List<CommandHistory> getAllHistory() { return historyRepo.findAll(); }
}
