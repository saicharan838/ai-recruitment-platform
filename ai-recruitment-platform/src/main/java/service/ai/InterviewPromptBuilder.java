package com.saicharan.ai_recruitment_platform.service.ai;

import com.saicharan.ai_recruitment_platform.entity.Job;
import com.saicharan.ai_recruitment_platform.entity.Resume;
import org.springframework.stereotype.Component;

@Component
public class InterviewPromptBuilder {

    public String buildPrompt(Job job, Resume resume) {

        return """
                You are an experienced technical interviewer.

                Generate 10 interview questions.

                Job Title:
                %s

                Job Description:
                %s

                Required Technologies:
                %s

                Candidate Resume Text:
                %s

                Rules:
                - Generate exactly 10 questions.
                - 3 EASY
                - 4 MEDIUM
                - 3 HARD
                - Cover Java, Spring Boot, SQL and System Design if applicable.
                - Return only JSON.

                JSON Format:

                [
                  {
                    "question":"...",
                    "category":"...",
                    "difficulty":"..."
                  }
                ]
                """
                .formatted(
                        job.getTitle(),
                        job.getDescription(),
                        job.getTechnologies(),
                        resume.getExtractedText()
                );
    }

}