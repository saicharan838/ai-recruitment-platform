package com.saicharan.ai_recruitment_platform.dto;

import lombok.Data;

@Data
public class InterviewQuestionResponse {

    private Long id;

    private String questionText;

    private String category;

    private String difficulty;

    private Long interviewRoundId;
}