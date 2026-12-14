package com.saicharan.ai_recruitment_platform.service.ai;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class RecruiterRagService {


    private final ChatClient chatClient;
    private final ResumeRagService resumeRagService;


    public RecruiterRagService(
            ChatClient.Builder chatClientBuilder,
            ResumeRagService resumeRagService
    ) {
        this.chatClient = chatClientBuilder.build();
        this.resumeRagService = resumeRagService;
    }



    public String analyzeCandidate(
            Long candidateId,
            String requirement
    ) {


        List<Document> documents =
                resumeRagService.searchCandidateResume(
                        requirement,
                        candidateId
                );



        String context = documents.stream()
                .map(Document::getText)
                .reduce("", (a, b) -> a + "\n" + b);



        String prompt = """
                You are an AI recruitment assistant.

                Analyze the candidate based only on the resume information.

                Resume:
                %s


                Recruiter Requirement:
                %s


                Provide:

                1. Overall Match
                2. Candidate Strengths
                3. Missing Skills
                4. Recommendation

                Keep the answer concise.
                """.formatted(context, requirement);



        return chatClient
                .prompt()
                .user(prompt)
                .call()
                .content();
    }

}