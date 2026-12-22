package io.github.shana65.enterprise_ai_assistant;

import io.github.shana65.enterprise_ai_assistant.practice.Document;
import io.github.shana65.enterprise_ai_assistant.service.DocumentSearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class EnterpriseAiAssistantApplication {

	@Autowired
    static DocumentSearchService documentSearchService = new DocumentSearchService();

	public static void main(String[] args) {
		SpringApplication.run(EnterpriseAiAssistantApplication.class, args);
		List<Document> documents = new ArrayList<>();

		documents.add(new Document(102L, "Order Processing Guide"));
		documents.add(new Document(102L, "Payment Policy"));
		documents.add(new Document(103L, "Order Processing Guide"));

		Document document = documentSearchService.findById(documents, 102L);
		System.out.println(document == null? null : document.getId() );
		System.out.println(document == null ? null : document.getTitle());
	}

}
