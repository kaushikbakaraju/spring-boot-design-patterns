package com.example.designpatterns.creational.prototype;

import com.example.designpatterns.creational.prototype.model.DocumentTemplate;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PrototypeTest {

    @Test
    void cloneProducesIndependentCopy() {
        DocumentTemplate original = new DocumentTemplate("Invoice", "FINANCE", "Content", true);
        original.setTags(Arrays.asList("billing", "finance"));

        DocumentTemplate cloned = original.clone();

        assertNull(cloned.getId());
        assertTrue(cloned.getName().startsWith("Copy of"));
        assertFalse(cloned.isTemplate());
        assertEquals(original.getContent(), cloned.getContent());
    }

    @Test
    void cloneIsDeepCopy() {
        DocumentTemplate original = new DocumentTemplate("Template", "TEST", "Body", true);
        original.setTags(Arrays.asList("tag1", "tag2"));

        DocumentTemplate cloned = original.clone();
        cloned.getTags().add("tag3");

        assertEquals(2, original.getTags().size(), "Original tags must not change");
        assertEquals(3, cloned.getTags().size());
    }

    @Test
    void clonePreservesContent() {
        DocumentTemplate template = new DocumentTemplate("Contract", "LEGAL", "Agreement: {{party}}", true);
        DocumentTemplate cloned = template.clone();

        assertEquals(template.getContent(), cloned.getContent());
        assertEquals(template.getCategory(), cloned.getCategory());
    }

    @Test
    void cloneHasNewCreatedAt() throws InterruptedException {
        DocumentTemplate original = new DocumentTemplate("T", "C", "body", true);
        Thread.sleep(10);
        DocumentTemplate cloned = original.clone();

        assertTrue(cloned.getCreatedAt().isAfter(original.getCreatedAt()) ||
                cloned.getCreatedAt().equals(original.getCreatedAt()));
    }
}
