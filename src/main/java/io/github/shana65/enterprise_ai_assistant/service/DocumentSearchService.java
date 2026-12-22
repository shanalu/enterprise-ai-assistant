package io.github.shana65.enterprise_ai_assistant.service;

import io.github.shana65.enterprise_ai_assistant.practice.Document;
import org.apache.catalina.util.StringUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;

@Service
public class DocumentSearchService {

    public Document findById(List<Document> documents, Long id) {
        if (CollectionUtils.isEmpty(documents) || id == null) {
            return null;
        }
        for (Document document : documents) {
            if (document != null && Objects.equals(document.getId(), id)) {
                return document;
            }
        }
        return null;
    }

    public List<Document> searchByTitle(List<Document> documents, String keyword) {
        List<Document> documentList = new ArrayList<>();
        if (CollectionUtils.isEmpty(documents) || !StringUtils.hasText(keyword)) {
            return documentList;
        }
        String lowerKeyword = keyword.strip().toLowerCase(Locale.ROOT);
        for (Document document : documents) {
            if (document != null && StringUtils.hasText(document.getTitle())
            && document.getTitle().toLowerCase(Locale.ROOT).contains(lowerKeyword)) {
                documentList.add(document);
            }
        }
        return documentList;
    }

}
