package com.example.designpatterns.creational.prototype.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "document_templates")
public class DocumentTemplate implements Cloneable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private String content;
    private boolean isTemplate;
    private Long clonedFromId;
    private LocalDateTime createdAt;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "doc_template_tags", joinColumns = @JoinColumn(name = "doc_id"))
    @Column(name = "tag")
    private List<String> tags = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "doc_template_meta", joinColumns = @JoinColumn(name = "doc_id"))
    @MapKeyColumn(name = "meta_key")
    @Column(name = "meta_value")
    private Map<String, String> metadata = new HashMap<>();

    public DocumentTemplate() {}

    public DocumentTemplate(String name, String category, String content, boolean isTemplate) {
        this.name = name;
        this.category = category;
        this.content = content;
        this.isTemplate = isTemplate;
        this.createdAt = LocalDateTime.now();
    }

    @Override
    public DocumentTemplate clone() {
        try {
            DocumentTemplate cloned = (DocumentTemplate) super.clone();
            cloned.id = null;
            cloned.name = "Copy of " + this.name;
            cloned.isTemplate = false;
            cloned.clonedFromId = this.id;
            cloned.createdAt = LocalDateTime.now();
            cloned.tags = new ArrayList<>(this.tags);
            cloned.metadata = new HashMap<>(this.metadata);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone failed", e);
        }
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public boolean isTemplate() { return isTemplate; }
    public void setTemplate(boolean template) { isTemplate = template; }
    public Long getClonedFromId() { return clonedFromId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
    public Map<String, String> getMetadata() { return metadata; }
    public void setMetadata(Map<String, String> metadata) { this.metadata = metadata; }
}
