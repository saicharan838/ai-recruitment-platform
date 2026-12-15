package com.saicharan.ai_recruitment_platform.service.ai;


import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class ResumeEmbeddingService {


    private final VectorStore vectorStore;


    public ResumeEmbeddingService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }



    public void storeResumeEmbedding(
            Long resumeId,
            Long candidateId,
            String resumeText
    ) {


        Map<String, Object> metadata = new HashMap<>();

        metadata.put("resumeId", resumeId);
        metadata.put("candidateId", candidateId);



        Document document = new Document(
                resumeText,
                metadata
        );


        vectorStore.add(
                List.of(document)
        );

    }

}