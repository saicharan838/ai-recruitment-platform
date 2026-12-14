package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.ApiResponse;
import com.saicharan.ai_recruitment_platform.dto.InterviewRoundRequest;
import com.saicharan.ai_recruitment_platform.entity.InterviewQuestion;
import com.saicharan.ai_recruitment_platform.entity.InterviewRound;
import com.saicharan.ai_recruitment_platform.service.InterviewRoundService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/interviews")
public class InterviewRoundController {


    private final InterviewRoundService interviewRoundService;

    private final com.saicharan.ai_recruitment_platform.service.ai.InterviewQuestionGeneratorService interviewQuestionGeneratorService;


    public InterviewRoundController(
            InterviewRoundService interviewRoundService,
            com.saicharan.ai_recruitment_platform.service.ai.InterviewQuestionGeneratorService interviewQuestionGeneratorService
    ) {

        this.interviewRoundService = interviewRoundService;
        this.interviewQuestionGeneratorService = interviewQuestionGeneratorService;

    }


    @PostMapping
    @PreAuthorize("hasRole('RECRUITER')")
    public ApiResponse<InterviewRound> createInterview(
            @Valid @RequestBody InterviewRoundRequest request
    ) {

        return new ApiResponse<>(
                true,
                "Interview created successfully",
                interviewRoundService.createInterviewRound(request)
        );

    }



    @PostMapping("/{roundId}/generate-questions")
    @PreAuthorize("hasRole('RECRUITER')")
    public ApiResponse<String> generateQuestions(
            @PathVariable Long roundId
    ) {

        interviewQuestionGeneratorService.generateQuestions(roundId);

        return new ApiResponse<>(
                true,
                "AI interview questions generated successfully",
                null
        );

    }



    @GetMapping("/{roundId}/questions")
    @PreAuthorize("hasRole('RECRUITER')")
    public ApiResponse<List<InterviewQuestion>> getQuestions(
            @PathVariable Long roundId
    ) {

        return new ApiResponse<>(
                true,
                "Interview questions fetched successfully",
                interviewQuestionGeneratorService.getQuestions(roundId)
        );

    }

}