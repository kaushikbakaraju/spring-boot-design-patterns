package com.example.designpatterns.behavioral.templatemethod.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "generated_reports")
public class GeneratedReport {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String format;
    @Column(length = 5000)
    private String content;
    private LocalDateTime generatedAt;

    public GeneratedReport() {}
    public GeneratedReport(String title, String format, String content) {
        this.title = title; this.format = format; this.content = content;
        this.generatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getFormat() { return format; }
    public String getContent() { return content; }
    public LocalDateTime getGeneratedAt() { return generatedAt; }
}
