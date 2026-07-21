package com.example.designpatterns.behavioral.memento.service;

import com.example.designpatterns.behavioral.memento.dao.EditorDocumentRepository;
import com.example.designpatterns.behavioral.memento.dao.EditorSnapshotRepository;
import com.example.designpatterns.behavioral.memento.model.EditorDocument;
import com.example.designpatterns.behavioral.memento.model.EditorSnapshot;
import com.example.designpatterns.common.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.util.List;

@Service
public class TextEditorService {
    private final EditorDocumentRepository docRepo;
    private final EditorSnapshotRepository snapshotRepo;

    public TextEditorService(EditorDocumentRepository docRepo, EditorSnapshotRepository snapshotRepo) {
        this.docRepo = docRepo; this.snapshotRepo = snapshotRepo;
    }

    @PostConstruct
    public void seed() {
        if (docRepo.count() == 0) {
            EditorDocument doc = docRepo.save(new EditorDocument("My First Document", "Hello, world!"));
            save(doc.getId(), "Initial version");
            edit(doc.getId(), "Hello, world! This is my first document.", 40);
            save(doc.getId(), "After first edit");
        }
    }

    @Transactional
    public EditorDocument createDocument(String title, String content) {
        return docRepo.save(new EditorDocument(title, content));
    }

    @Transactional
    public EditorSnapshot save(Long docId, String label) {
        EditorDocument doc = docRepo.findById(docId).orElseThrow(() -> new NotFoundException("Document not found: " + docId));
        return snapshotRepo.save(new EditorSnapshot(docId, doc.getContent(), doc.getCursorPosition(), label));
    }

    @Transactional
    public EditorDocument edit(Long docId, String newContent, int cursorPosition) {
        EditorDocument doc = docRepo.findById(docId).orElseThrow(() -> new NotFoundException("Document not found: " + docId));
        doc.setContent(newContent);
        doc.setCursorPosition(cursorPosition);
        return docRepo.save(doc);
    }

    @Transactional
    public EditorDocument restore(Long docId, Long snapshotId) {
        EditorDocument doc = docRepo.findById(docId).orElseThrow(() -> new NotFoundException("Document not found: " + docId));
        EditorSnapshot snapshot = snapshotRepo.findById(snapshotId).orElseThrow(() -> new NotFoundException("Snapshot not found: " + snapshotId));
        doc.setContent(snapshot.getSavedContent());
        doc.setCursorPosition(snapshot.getSavedCursorPosition());
        return docRepo.save(doc);
    }

    public EditorDocument findDocument(Long docId) {
        return docRepo.findById(docId).orElseThrow(() -> new NotFoundException("Document not found: " + docId));
    }

    public List<EditorSnapshot> getSnapshots(Long docId) {
        return snapshotRepo.findByDocumentIdOrderBySavedAtDesc(docId);
    }

    public List<EditorDocument> findAllDocuments() { return docRepo.findAll(); }
}
