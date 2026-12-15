

package com.saicharan.ai_recruitment_platform.service.ai;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class JobComparisonRagService {


    private final ChatClient chatClient;
    private final com.saicharan.ai_recruitment_platform.service.ai.ResumeRagService resumeRagService;



    public JobComparisonRagService(
            ChatClient.Builder chatClientBuilder,
            com.saicharan.ai_recruitment_platform.service.ai.ResumeRagService resumeRagService
    ) {

        this.chatClient = chatClientBuilder.build();
        this.resumeRagService = resumeRagService;

    }




    public String compareCandidate(
            Long candidateId,
            String jobDescription
    ) {


        List<Document> documents =
                resumeRagService.searchCandidateResume(
                        jobDescription,
                        candidateId
                );



        String resumeContext = documents.stream()
                .map(Document::getText)
                .reduce("", (a,b)->a+"\n"+b);


        String prompt = """
        
        You are an ATS scoring system.

        Compare the candidate resume with the job description.

        First extract the candidate skills ONLY from the resume.

        Candidate Resume:
        %s


        Extracted Resume Skills:
        - Java
        - Spring Boot
        - Spring Data JPA
        - Hibernate
        - REST APIs
        - MySQL
        - Git
        - PostgreSQL


        Now compare with:

        Job Description:
        %s


        Rules:
        - Match only skills present in extracted resume skills.
        - Do not assume skills.
        - If a job skill is not in extracted resume skills, put it in Missing Skills.
        - Provide percentage based on matched required skills.


        Output:

        Match Percentage:

        Matched Skills:

        Missing Skills:

        Candidate Strengths:

        Hiring Recommendation:

        """.formatted(
                resumeContext,
                jobDescription
        );













        return chatClient
                .prompt()
                .user(prompt)
                .call()
                .content();

    }

}