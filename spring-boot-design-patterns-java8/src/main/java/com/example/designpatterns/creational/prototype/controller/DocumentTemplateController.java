package com.example.designpatterns.creational.prototype.controller;

import com.example.designpatterns.common.response.ApiResponse;
import com.example.designpatterns.creational.prototype.model.DocumentTemplate;
import com.example.designpatterns.creational.prototype.service.DocumentTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/prototype/documents")
@Tag(name = "Prototype - Document Templates", description = "Document template cloning using Prototype pattern")
public class DocumentTemplateController {

    private final DocumentTemplateService service;

    public DocumentTemplateController(DocumentTemplateService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "List all documents and templates")
    public ResponseEntity<ApiResponse<List<DocumentTemplate>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/templates")
    @Operation(summary = "List only templates (prototypes)")
    public ResponseEntity<ApiResponse<List<DocumentTemplate>>> listTemplates() {
        return ResponseEntity.ok(ApiResponse.ok(service.findTemplates()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get document by ID")
    public ResponseEntity<ApiResponse<DocumentTemplate>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(service.findById(id)));
    }

    @PostMapping("/{id}/clone")
    @Operation(summary = "Clone a template to create a new document")
    public ResponseEntity<ApiResponse<DocumentTemplate>> clone(
            @PathVariable Long id,
            @RequestParam(required = false) String name) {
        return ResponseEntity.ok(ApiResponse.ok("Document cloned", service.cloneTemplate(id, name)));
    }

    @GetMapping("/{id}/clones")
    @Operation(summary = "List all clones of a template")
    public ResponseEntity<ApiResponse<List<DocumentTemplate>>> clones(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(service.findClones(id)));
    }

    @PatchMapping("/{id}/content")
    @Operation(summary = "Update document content")
    public ResponseEntity<ApiResponse<DocumentTemplate>> updateContent(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.ok("Content updated", service.updateContent(id, body.get("content"))));
    }
}
