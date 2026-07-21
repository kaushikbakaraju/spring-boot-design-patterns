package com.example.designpatterns.behavioral.memento.dao;

import com.example.designpatterns.behavioral.memento.model.EditorDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EditorDocumentRepository extends JpaRepository<EditorDocument, Long> {}
