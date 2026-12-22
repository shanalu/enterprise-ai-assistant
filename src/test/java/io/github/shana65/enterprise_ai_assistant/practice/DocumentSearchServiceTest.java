package io.github.shana65.enterprise_ai_assistant.practice;

import io.github.shana65.enterprise_ai_assistant.service.DocumentSearchService;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DocumentSearchServiceTest {

    private final DocumentSearchService documentSearchService =
            new DocumentSearchService();

    @Test
    void shouldReturnMatchingDocuments() {
        // Arrange
        List<Document> documents = List.of(
                new Document(1L, "Java Spring Boot"),
                new Document(2L, "Python AI")
        );

        // Act
        List<Document> result = documentSearchService.searchByTitle(documents, "Java");

        // Assert
        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());
    }

    @Test
    void shouldReturnMatchingBlank() {
        // Arrange
        List<Document> documents = List.of(
                new Document(1L, "Java Spring Boot"),
                new Document(2L, "Python AI")
        );

        // Act
        List<Document> result = documentSearchService.searchByTitle(documents, "\u3000Java\u3000");

        // Assert
        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());
    }

    @Test
    void shouldReturnMissing() {
        // Arrange
        List<Document> documents = List.of(
                new Document(1L, "Java Spring Boot"),
                new Document(2L, "Python AI")
        );

        // Act
        List<Document> result = documentSearchService.searchByTitle(documents, "Script");

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void documentIsNull() {
        // Arrange
        List<Document> documents = null;

        // Act
        List<Document> result = documentSearchService.searchByTitle(documents, "Java");

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void documentIsEmpty() {
        // Arrange
        List<Document> documents = new ArrayList<>();

        // Act
        List<Document> result = documentSearchService.searchByTitle(documents, "Java");

        // Assert
        assertEquals(0, result.size());
    }

    @Test
    void keywordIsNull() {
        // Arrange
        List<Document> documents = List.of(
                new Document(1L, "Java Spring Boot"),
                new Document(2L, "Python AI")
        );

        // Act
        List<Document> result = documentSearchService.searchByTitle(documents, null);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void keywordIsBlank() {
        // Arrange
        List<Document> documents = List.of(
                new Document(1L, "Java Spring Boot"),
                new Document(2L, "Python AI")
        );

        // Act
        List<Document> result = documentSearchService.searchByTitle(documents, " ");

        // Assert
        assertEquals(0, result.size());
    }

    @Test
    void keywordIsEmptyString() {
        // Arrange
        List<Document> documents = List.of(
                new Document(1L, "Java Spring Boot"),
                new Document(2L, "Python AI")
        );

        // Act
        List<Document> result = documentSearchService.searchByTitle(documents, "");

        // Assert
        assertEquals(0, result.size());
    }

    @Test
    void nullInDocuments() {
        // Arrange
        List<Document> documents = new ArrayList<>();
        documents.add(null);
        documents.add(new Document(2L, "Python AI"));

        // Act
        List<Document> result = documentSearchService.searchByTitle(documents, "Python");

        // Assert
        assertEquals(1, result.size());
        assertEquals(2L, result.get(0).getId());
    }

    @Test
    void nullInDocumentTitle() {
        // Arrange
        List<Document> documents = List.of(
                new Document(1L, null),
                new Document(2L, "Python AI")
        );

        // Act
        List<Document> result = documentSearchService.searchByTitle(documents, "Python");

        // Assert
        assertEquals(1, result.size());
        assertEquals(2L, result.get(0).getId());
    }

    @Test
    void shouldPreserveDuplicateTitlesAndOrder() {
        // Arrange
        List<Document> documents = List.of(
                new Document(3L, "Java Spring Boot"),
                new Document(2L, "Python AI"),
                new Document(1L, "Java Spring Boot"),
                new Document(4L, "Java Spring")
        );

        // Act
        List<Document> result =
                documentSearchService.searchByTitle(documents, "Java");

        // Assert
        assertEquals(3, result.size());
        assertEquals(3L, result.get(0).getId());
        assertEquals(1L, result.get(1).getId());
        assertEquals(4L, result.get(2).getId());
    }

    @Test
    void returnChangeList() {
        // Arrange
        List<Document> documents = List.of(
                new Document(1L, "Java Spring Boot"),
                new Document(2L, "Python AI")
        );

        // Act
        List<Document> result = documentSearchService.searchByTitle(documents, "Script");
        result.add(new Document(1L, "title"));
        // Assert
        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());
    }

    @Test
    void documentTitleNotChanged() {
        // Arrange
        List<Document> documents = List.of(
                new Document(1L, "Java Spring Boot"),
                new Document(2L, "Python AI")
        );

        // Act
        List<Document> result = documentSearchService.searchByTitle(documents, "Python");

        // Assert
        assertEquals(2, documents.size());
        assertEquals("Java Spring Boot", documents.get(0).getTitle());
        assertEquals("Python AI", documents.get(1).getTitle());
    }

    @Test
    void shouldIgnoreCaseWhenSearching() {
        // Arrange
        List<Document> documents = List.of(
                new Document(1L, "Java Spring Boot"),
                new Document(2L, "JAVA"),
                new Document(3L, "java"),
                new Document(4L, "Python AI")
        );

        // Act
        List<Document> result =
                documentSearchService.searchByTitle(documents, "jAvA");

        // Assert
        assertEquals(3, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(2L, result.get(1).getId());
        assertEquals(3L, result.get(2).getId());
    }

}
