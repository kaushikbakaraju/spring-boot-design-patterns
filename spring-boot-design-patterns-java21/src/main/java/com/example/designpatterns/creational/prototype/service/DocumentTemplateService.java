package com.example.designpatterns.creational.prototype.service;

import com.example.designpatterns.common.exception.NotFoundException;
import com.example.designpatterns.creational.prototype.dao.DocumentTemplateRepository;
import com.example.designpatterns.creational.prototype.model.DocumentTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DocumentTemplateService {

    private final DocumentTemplateRepository repository;

    public DocumentTemplateService(DocumentTemplateRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            DocumentTemplate invoiceTemplate = new DocumentTemplate("Invoice Template", "FINANCE", "INVOICE\nDate: {{date}}\nBill To: {{customer}}\nAmount: ${{amount}}", true);
            invoiceTemplate.setTags(Arrays.asList("billing", "finance", "official"));
            invoiceTemplate.setMetadata(new HashMap<String, String>() {{ put("version", "2.1"); put("author", "Finance Team"); }});
            repository.save(invoiceTemplate);

            DocumentTemplate contractTemplate = new DocumentTemplate("Service Contract", "LEGAL", "SERVICE AGREEMENT\nParties: {{party1}} and {{party2}}\nTerm: {{startDate}} to {{endDate}}\nScope: {{scope}}", true);
            contractTemplate.setTags(Arrays.asList("legal", "contract", "agreement"));
            contractTemplate.setMetadata(new HashMap<String, String>() {{ put("version", "3.0"); put("jurisdiction", "US"); }});
            repository.save(contractTemplate);
        }
    }

    public List<DocumentTemplate> findAll() { return repository.findAll(); }

    public List<DocumentTemplate> findTemplates() { return repository.findByIsTemplate(true); }

    public DocumentTemplate findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Document not found: " + id));
    }

    @Transactional
    public DocumentTemplate cloneTemplate(Long templateId, String newName) {
        DocumentTemplate original = findById(templateId);
        if (!original.isTemplate()) {
            throw new IllegalArgumentException("Only templates can be cloned");
        }
        DocumentTemplate cloned = original.clone();
        if (newName != null && !newName.isBlank()) {
            cloned.setName(newName);
        }
        return repository.save(cloned);
    }

    @Transactional
    public DocumentTemplate create(DocumentTemplate template) {
        return repository.save(template);
    }

    @Transactional
    public DocumentTemplate updateContent(Long id, String content) {
        DocumentTemplate doc = findById(id);
        doc.setContent(content);
        return repository.save(doc);
    }

    public List<DocumentTemplate> findClones(Long originalId) {
        return repository.findByClonedFromId(originalId);
    }
}
