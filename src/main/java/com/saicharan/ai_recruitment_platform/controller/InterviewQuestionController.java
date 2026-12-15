package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.ApiResponse;
import com.saicharan.ai_recruitment_platform.dto.InterviewQuestionRequest;
import com.saicharan.ai_recruitment_platform.dto.InterviewQuestionResponse;
import com.saicharan.ai_recruitment_platform.entity.InterviewQuestion;
import com.saicharan.ai_recruitment_platform.service.InterviewQuestionService;
import com.saicharan.ai_recruitment_platform.service.ai.InterviewQuestionGeneratorService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/questions")
public class InterviewQuestionController {


    private final InterviewQuestionService interviewQuestionService;

    private final InterviewQuestionGeneratorService interviewQuestionGeneratorService;



    public InterviewQuestionController(
            InterviewQuestionService interviewQuestionService,
            InterviewQuestionGeneratorService interviewQuestionGeneratorService
    ) {

        this.interviewQuestionService = interviewQuestionService;
        this.interviewQuestionGeneratorService =
                interviewQuestionGeneratorService;

    }



    // Manual question creation

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<InterviewQuestionResponse> createQuestion(
            @Valid @RequestBody InterviewQuestionRequest request
    ) {


        return new ApiResponse<>(
                true,
                "Question created successfully",
                interviewQuestionService.createQuestion(request)
        );

    }




    // Get all questions

    @GetMapping
    public ApiResponse<List<InterviewQuestionResponse>> getAllQuestions() {


        return new ApiResponse<>(
                true,
                "Questions fetched successfully",
                interviewQuestionService.getAllQuestions()
        );

    }




    // AI Question Generation

    @PostMapping("/generate/{roundId}")
    public ResponseEntity<?> generateAIQuestions(
            @PathVariable Long roundId
    ) {


        String response =
                interviewQuestionGeneratorService
                        .generateQuestions(roundId);


        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "AI questions generated successfully",
                        response
                )
        );

    }





    // Get questions by interview round

    @GetMapping("/round/{roundId}")
    public ResponseEntity<?> getQuestionsByRound(
            @PathVariable Long roundId
    ) {


        List<InterviewQuestion> questions =
                interviewQuestionGeneratorService
                        .getQuestions(roundId);


        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Interview questions fetched successfully",
                        questions
                )
        );

    }

}