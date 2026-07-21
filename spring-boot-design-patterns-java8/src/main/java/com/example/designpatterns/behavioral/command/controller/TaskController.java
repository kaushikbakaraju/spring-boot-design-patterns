package com.example.designpatterns.behavioral.command.controller;

import com.example.designpatterns.behavioral.command.model.CommandHistory;
import com.example.designpatterns.behavioral.command.model.Task;
import com.example.designpatterns.behavioral.command.service.TaskCommandService;
import com.example.designpatterns.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/command/tasks")
@Tag(name = "Command - Task Manager", description = "Task operations with undo history using Command pattern")
public class TaskController {
    private final TaskCommandService service;
    public TaskController(TaskCommandService service) { this.service = service; }

    @PostMapping
    @Operation(summary = "Create a new task")
    public ResponseEntity<ApiResponse<Task>> create(@RequestBody Task task) {
        return ResponseEntity.ok(ApiResponse.ok("Task created", service.createTask(task)));
    }

    @PostMapping("/{id}/complete")
    @Operation(summary = "Execute Complete command on a task")
    public ResponseEntity<ApiResponse<CommandHistory>> complete(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Task completed", service.completeTask(id)));
    }

    @PostMapping("/{id}/assign")
    @Operation(summary = "Execute Assign command on a task")
    public ResponseEntity<ApiResponse<CommandHistory>> assign(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.ok("Task assigned", service.assignTask(id, body.get("assignee"))));
    }

    @PostMapping("/undo")
    @Operation(summary = "Undo the last executed command")
    public ResponseEntity<ApiResponse<CommandHistory>> undo() {
        return ResponseEntity.ok(ApiResponse.ok("Command undone", service.undoLastCommand()));
    }

    @GetMapping
    @Operation(summary = "List all tasks")
    public ResponseEntity<ApiResponse<List<Task>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/history")
    @Operation(summary = "View full command history")
    public ResponseEntity<ApiResponse<List<CommandHistory>>> history() {
        return ResponseEntity.ok(ApiResponse.ok(service.getAllHistory()));
    }

    @GetMapping("/{id}/history")
    @Operation(summary = "View command history for a specific task")
    public ResponseEntity<ApiResponse<List<CommandHistory>>> taskHistory(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(service.getHistory(id)));
    }
}
