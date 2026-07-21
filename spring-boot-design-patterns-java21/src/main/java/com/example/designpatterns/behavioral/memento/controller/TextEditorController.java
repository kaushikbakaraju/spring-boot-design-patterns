package com.example.designpatterns.behavioral.memento.controller;

import com.example.designpatterns.behavioral.memento.model.EditorDocument;
import com.example.designpatterns.behavioral.memento.model.EditorSnapshot;
import com.example.designpatterns.behavioral.memento.service.TextEditorService;
import com.example.designpatterns.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/memento/editor")
@Tag(name = "Memento - Text Editor", description = "Save and restore editor state using Memento pattern")
public class TextEditorController {
    private final TextEditorService service;
    public TextEditorController(TextEditorService service) { this.service = service; }

    @PostMapping("/documents")
    @Operation(summary = "Create a new document")
    public ResponseEntity<ApiResponse<EditorDocument>> create(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.ok("Document created", service.createDocument(body.get("title"), body.get("content"))));
    }

    @GetMapping("/documents")
    @Operation(summary = "List all documents")
    public ResponseEntity<ApiResponse<List<EditorDocument>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAllDocuments()));
    }

    @GetMapping("/documents/{id}")
    @Operation(summary = "Get document current state")
    public ResponseEntity<ApiResponse<EditorDocument>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(service.findDocument(id)));
    }

    @PutMapping("/documents/{id}")
    @Operation(summary = "Edit document content")
    public ResponseEntity<ApiResponse<EditorDocument>> edit(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        int cursor = body.containsKey("cursorPosition") ? Integer.parseInt(body.get("cursorPosition").toString()) : 0;
        return ResponseEntity.ok(ApiResponse.ok("Document edited", service.edit(id, (String) body.get("content"), cursor)));
    }

    @PostMapping("/documents/{id}/save")
    @Operation(summary = "Save a named snapshot (memento) of the current state")
    public ResponseEntity<ApiResponse<EditorSnapshot>> saveSnapshot(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.ok("Snapshot saved", service.save(id, body.get("label"))));
    }

    @PostMapping("/documents/{id}/restore/{snapshotId}")
    @Operation(summary = "Restore document from a named snapshot")
    public ResponseEntity<ApiResponse<EditorDocument>> restore(@PathVariable Long id, @PathVariable Long snapshotId) {
        return ResponseEntity.ok(ApiResponse.ok("Document restored", service.restore(id, snapshotId)));
    }

    @GetMapping("/documents/{id}/snapshots")
    @Operation(summary = "List all saved snapshots for a document")
    public ResponseEntity<ApiResponse<List<EditorSnapshot>>> snapshots(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(service.getSnapshots(id)));
    }
}
