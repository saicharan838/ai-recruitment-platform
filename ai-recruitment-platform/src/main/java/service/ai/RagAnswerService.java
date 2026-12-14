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


        try {


            List<Document> documents =
                    resumeRagService.searchResume(question);



            if(documents.isEmpty()) {

                return "No relevant resume information found.";

            }



            String context =
                    documents.stream()

                            .map(Document::getText)

                            .reduce(
                                    "",
                                    (a,b) -> a + "\n" + b
                            );



            String prompt = """

            You are an AI Recruitment Assistant.


            Use ONLY the provided resume context.

            Resume Context:

            %s


            Candidate Question:

            %s


            Instructions:

            1. Answer clearly.
            2. Mention relevant skills.
            3. Do not invent experience.
            4. If information is missing, say it is not available.


            """.formatted(
                    context,
                    question
            );



            return chatClient

                    .prompt()

                    .user(prompt)

                    .call()

                    .content();



        }
        catch(Exception e){


            return "AI service failed: "
                    + e.getMessage();

        }


    }


}