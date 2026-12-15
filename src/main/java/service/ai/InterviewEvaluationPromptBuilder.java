package com.saicharan.ai_recruitment_platform.service.ai;


import org.springframework.stereotype.Component;


@Component
public class InterviewEvaluationPromptBuilder {


    public String buildPrompt(
            String question,
            String answer
    ){

        return """

        You are an expert technical interviewer.

        Evaluate the candidate answer.

        Question:
        %s


        Candidate Answer:
        %s


        Give evaluation.

        Return JSON only:

        {
          "score":8,
          "strengths":"...",
          "improvements":"...",
          "feedback":"..."
        }

        Score should be between 0 and 10.

        """.formatted(
                question,
                answer
        );

    }

}