package com.example.designpatterns.behavioral.memento.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "editor_snapshots")
public class EditorSnapshot {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long documentId;
    @Column(length = 10000)
    private String savedContent;
    private int savedCursorPosition;
    private String label;
    private LocalDateTime savedAt;

    public EditorSnapshot() {}
    public EditorSnapshot(Long documentId, String content, int cursor, String label) {
        this.documentId = documentId; this.savedContent = content;
        this.savedCursorPosition = cursor; this.label = label; this.savedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getDocumentId() { return documentId; }
    public String getSavedContent() { return savedContent; }
    public int getSavedCursorPosition() { return savedCursorPosition; }
    public String getLabel() { return label; }
    public LocalDateTime getSavedAt() { return savedAt; }
}
