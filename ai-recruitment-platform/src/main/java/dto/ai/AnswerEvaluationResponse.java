package com.saicharan.ai_recruitment_platform.dto.ai;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnswerEvaluationResponse {


    private Integer score;


    private String strengths;


    private String improvements;


    private String feedback;

}