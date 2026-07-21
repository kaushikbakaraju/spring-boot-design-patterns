package com.example.designpatterns.structural.proxy.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reports")
public class Report {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String category;
    @Column(length = 2000)
    private String content;
    private String requiredRole;
    private LocalDateTime createdAt;

    public Report() {}
    public Report(String title, String category, String content, String requiredRole) {
        this.title = title; this.category = category; this.content = content;
        this.requiredRole = requiredRole; this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getContent() { return content; }
    public String getRequiredRole() { return requiredRole; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
