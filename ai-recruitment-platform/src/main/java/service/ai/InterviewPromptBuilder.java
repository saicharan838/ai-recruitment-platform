package com.saicharan.ai_recruitment_platform.service.ai;


import org.springframework.stereotype.Component;


@Component
public class InterviewPromptBuilder {


    public String buildPrompt(

            String jobTitle,

            String jobDescription,

            String candidateSkills,

            String difficulty,

            int numberOfQuestions

    ) {


        return """

        You are an expert technical interviewer.


        Generate interview questions for a candidate.


        Job Role:
        %s


        Job Description:
        %s


        Candidate Skills:
        %s


        Difficulty:
        %s



        Rules:

        1. Generate exactly %d questions.
        2. Questions must match candidate skills.
        3. Include practical industry scenarios.
        4. Avoid generic questions.
        5. Focus on Java, Spring Boot, Database and API concepts.
        6. Return ONLY JSON.



        JSON Format:

        [
          {
            "questionText":"Question",
            "category":"Java",
            "difficulty":"Medium"
          }
        ]


        """.formatted(

                jobTitle,

                jobDescription,

                candidateSkills,

                difficulty,

                numberOfQuestions

        );

    }

}