package com.example.designpatterns.behavioral.memento.dao;

import com.example.designpatterns.behavioral.memento.model.EditorSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EditorSnapshotRepository extends JpaRepository<EditorSnapshot, Long> {
    List<EditorSnapshot> findByDocumentIdOrderBySavedAtDesc(Long documentId);
}
