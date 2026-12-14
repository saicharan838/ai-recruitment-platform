package com.saicharan.ai_recruitment_platform.service.ai;


import org.springframework.stereotype.Component;


@Component
public class InterviewEvaluationPromptBuilder {


    public String buildPrompt(
            String question,
            String answer
    ) {


        return """
                You are a technical interviewer.

                Evaluate the candidate answer.

                Interview Question:
                %s


                Candidate Answer:
                %s


                Return ONLY valid JSON.

                JSON format:

                {
                  "score": 8,
                  "strengths": "Good explanation",
                  "improvements": "Explain concepts deeper",
                  "feedback": "Overall feedback"
                }


                Score should be between 1 and 10.

                Do not add markdown.
                Do not add explanations outside JSON.

                """
                .formatted(
                        question,
                        answer
                );
    }
}