package com.example.designpatterns.behavioral.interpreter.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "discount_rules")
public class DiscountRule {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String ruleName;
    private String expression;
    private String description;
    private boolean active;
    private LocalDateTime createdAt;

    public DiscountRule() {}
    public DiscountRule(String ruleName, String expression, String description) {
        this.ruleName = ruleName; this.expression = expression;
        this.description = description; this.active = true; this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getRuleName() { return ruleName; }
    public String getExpression() { return expression; }
    public String getDescription() { return description; }
    public boolean isActive() { return active; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
