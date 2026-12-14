package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.ApiResponse;
import com.saicharan.ai_recruitment_platform.dto.ai.InterviewAnswerRequest;
import com.saicharan.ai_recruitment_platform.entity.InterviewAnswer;
import com.saicharan.ai_recruitment_platform.entity.InterviewQuestion;
import com.saicharan.ai_recruitment_platform.entity.InterviewRound;
import com.saicharan.ai_recruitment_platform.repository.InterviewAnswerRepository;
import com.saicharan.ai_recruitment_platform.repository.InterviewQuestionRepository;
import com.saicharan.ai_recruitment_platform.repository.InterviewRoundRepository;
import com.saicharan.ai_recruitment_platform.service.ai.InterviewEvaluationService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/interview")
public class InterviewAnswerController {


    private final InterviewAnswerRepository answerRepository;

    private final InterviewQuestionRepository questionRepository;

    private final InterviewRoundRepository roundRepository;

    private final InterviewEvaluationService evaluationService;



    public InterviewAnswerController(
            InterviewAnswerRepository answerRepository,
            InterviewQuestionRepository questionRepository,
            InterviewRoundRepository roundRepository,
            InterviewEvaluationService evaluationService
    ) {

        this.answerRepository = answerRepository;
        this.questionRepository = questionRepository;
        this.roundRepository = roundRepository;
        this.evaluationService = evaluationService;

    }



    @PostMapping("/answer")
    public ApiResponse<InterviewAnswer> submitAnswer(
            @Valid @RequestBody InterviewAnswerRequest request
    ) {


        InterviewQuestion question =
                questionRepository.findById(
                                request.getInterviewQuestionId()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Question not found"
                                )
                        );


        InterviewRound round =
                roundRepository.findById(
                                request.getInterviewRoundId()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Interview round not found"
                                )
                        );


        InterviewAnswer answer =
                new InterviewAnswer();


        answer.setAnswerText(
                request.getAnswerText()
        );


        answer.setInterviewQuestion(
                question
        );


        answer.setInterviewRound(
                round
        );


        InterviewAnswer saved =
                answerRepository.save(answer);



        return new ApiResponse<>(
                true,
                "Interview answer submitted successfully",
                saved
        );

    }




    @PostMapping("/evaluate/{answerId}")
    public ApiResponse<?> evaluateAnswer(
            @PathVariable Long answerId
    )
            throws Exception {


        return new ApiResponse<>(
                true,
                "Interview answer evaluated successfully",
                evaluationService.evaluateAnswer(answerId)
        );

    }

}