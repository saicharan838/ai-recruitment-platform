package com.saicharan.ai_recruitment_platform.dto.ai;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class InterviewAnswerRequest {


    @NotNull(message = "Interview question id is required")
    private Long interviewQuestionId;



    @NotNull(message = "Interview round id is required")
    private Long interviewRoundId;



    @NotBlank(message = "Answer text is required")
    private String answerText;

}