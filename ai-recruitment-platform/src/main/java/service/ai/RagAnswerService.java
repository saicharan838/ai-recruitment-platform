package com.saicharan.ai_recruitment_platform.service.ai;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class RagAnswerService {


    private final ChatClient chatClient;
    private final com.saicharan.ai_recruitment_platform.service.ai.ResumeRagService resumeRagService;


    public RagAnswerService(
            ChatClient.Builder chatClientBuilder,
            com.saicharan.ai_recruitment_platform.service.ai.ResumeRagService resumeRagService
    ) {
        this.chatClient = chatClientBuilder.build();
        this.resumeRagService = resumeRagService;
    }


    public String generateAnswer(String question) {


        List<Document> documents =
                resumeRagService.searchResume(question);


        String context = documents.stream()
                .map(Document::getText)
                .reduce("", (a, b) -> a + "\n" + b);



        String prompt = """
        You are an AI recruitment assistant.

        Use the resume information below to answer the question.

        Resume Information:
        %s

        Question:
        %s

        Give a short and clear answer.
        Mention the relevant skills or experience from the resume.
        Do not say information not found if the answer exists in the resume.
        """.formatted(context, question);



        return chatClient
                .prompt()
                .user(prompt)
                .call()
                .content();
    }
}