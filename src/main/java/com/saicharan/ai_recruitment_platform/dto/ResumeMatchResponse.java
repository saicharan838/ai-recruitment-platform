package com.saicharan.ai_recruitment_platform.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResumeMatchResponse {

    private double matchScore;

    private String feedback;
}