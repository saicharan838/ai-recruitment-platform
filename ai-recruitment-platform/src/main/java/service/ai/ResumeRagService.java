package com.saicharan.ai_recruitment_platform.service.ai;


import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ResumeRagService {


    private final VectorStore vectorStore;


    public ResumeRagService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }



    public List<Document> searchResume(String query) {

        return vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(query)
                        .topK(3)
                        .build()
        );
    }



    public List<Document> searchCandidateResume(
            String query,
            Long candidateId
    ) {


        return vectorStore.similaritySearch(

                SearchRequest.builder()
                        .query(query)
                        .topK(3)
                        .filterExpression(
                                "candidateId == " + candidateId
                        )
                        .build()

        );

    }

}