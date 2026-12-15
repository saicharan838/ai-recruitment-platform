package com.saicharan.ai_recruitment_platform.service.ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saicharan.ai_recruitment_platform.dto.ai.AnswerEvaluationResponse;
import com.saicharan.ai_recruitment_platform.entity.InterviewAnswer;
import com.saicharan.ai_recruitment_platform.entity.InterviewEvaluation;
import com.saicharan.ai_recruitment_platform.repository.InterviewAnswerRepository;
import com.saicharan.ai_recruitment_platform.repository.InterviewEvaluationRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;


@Service
public class InterviewEvaluationService {


    private final ChatClient chatClient;

    private final ObjectMapper objectMapper;

    private final InterviewAnswerRepository interviewAnswerRepository;

    private final InterviewEvaluationRepository interviewEvaluationRepository;

    private final com.saicharan.ai_recruitment_platform.service.ai.InterviewEvaluationPromptBuilder promptBuilder;



    public InterviewEvaluationService(
            ChatClient.Builder chatClientBuilder,
            ObjectMapper objectMapper,
            InterviewAnswerRepository interviewAnswerRepository,
            InterviewEvaluationRepository interviewEvaluationRepository,
            com.saicharan.ai_recruitment_platform.service.ai.InterviewEvaluationPromptBuilder promptBuilder
    ) {

        this.chatClient = chatClientBuilder.build();
        this.objectMapper = objectMapper;
        this.interviewAnswerRepository = interviewAnswerRepository;
        this.interviewEvaluationRepository = interviewEvaluationRepository;
        this.promptBuilder = promptBuilder;

    }



    public InterviewEvaluation evaluateAnswer(Long answerId)
            throws Exception {


        InterviewAnswer answer =
                interviewAnswerRepository.findById(answerId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Answer not found"
                                )
                        );


        String question =
                answer.getInterviewQuestion()
                        .getQuestionText();


        String prompt =
                promptBuilder.buildPrompt(
                        question,
                        answer.getAnswerText()
                );


        String response =
                chatClient
                        .prompt(prompt)
                        .call()
                        .content();


        response =
                response
                        .replace("```json", "")
                        .replace("```", "")
                        .trim();


        AnswerEvaluationResponse evaluationResponse =
                objectMapper.readValue(
                        response,
                        AnswerEvaluationResponse.class
                );


        InterviewEvaluation evaluation =
                new InterviewEvaluation();


        evaluation.setScore(
                evaluationResponse.getScore()
        );


        evaluation.setStrengths(
                evaluationResponse.getStrengths()
        );


        evaluation.setImprovements(
                evaluationResponse.getImprovements()
        );


        evaluation.setFeedback(
                evaluationResponse.getFeedback()
        );


        evaluation.setInterviewAnswer(
                answer
        );


        return interviewEvaluationRepository.save(
                evaluation
        );

    }

}