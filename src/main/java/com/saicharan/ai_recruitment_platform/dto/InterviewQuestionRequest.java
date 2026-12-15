package com.saicharan.ai_recruitment_platform.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class InterviewQuestionRequest {


    @NotBlank(message = "Question text is required")
    private String questionText;


    @NotBlank(message = "Category is required")
    private String category;


    @NotBlank(message = "Difficulty is required")
    private String difficulty;


    @NotNull(message = "Interview round id is required")
    private Long interviewRoundId;

}