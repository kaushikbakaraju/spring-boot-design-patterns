package com.example.designpatterns.creational.prototype.dao;

import com.example.designpatterns.creational.prototype.model.DocumentTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocumentTemplateRepository extends JpaRepository<DocumentTemplate, Long> {
    List<DocumentTemplate> findByIsTemplate(boolean isTemplate);
    List<DocumentTemplate> findByCategory(String category);
    List<DocumentTemplate> findByClonedFromId(Long originalId);
}
