package com.example.designpatterns.behavioral.memento.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "editor_documents")
public class EditorDocument {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length = 10000)
    private String content;
    private int cursorPosition;
    private LocalDateTime lastSaved;

    public EditorDocument() {}
    public EditorDocument(String title, String content) {
        this.title = title; this.content = content; this.cursorPosition = 0; this.lastSaved = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; this.lastSaved = LocalDateTime.now(); }
    public int getCursorPosition() { return cursorPosition; }
    public void setCursorPosition(int cursorPosition) { this.cursorPosition = cursorPosition; }
    public LocalDateTime getLastSaved() { return lastSaved; }
}
