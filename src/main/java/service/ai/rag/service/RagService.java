package com.saicharan.ai_recruitment_platform.service.ai.rag;

import com.saicharan.ai_recruitment_platform.service.ai.rag.entity.DocumentEntity;
import com.saicharan.ai_recruitment_platform.service.ai.rag.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RagService {

    private final DocumentRepository documentRepository;


    public DocumentEntity saveDocument(
            String content,
            String documentType,
            Long referenceId
    ) {

        DocumentEntity document = new DocumentEntity();

        document.setContent(content);
        document.setDocumentType(documentType);
        document.setReferenceId(referenceId);

        return documentRepository.save(document);
    }


    public List<DocumentEntity> getAllDocuments() {

        return documentRepository.findAll();
    }
}