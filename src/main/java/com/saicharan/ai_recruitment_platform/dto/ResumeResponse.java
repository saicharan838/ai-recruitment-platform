package com.saicharan.ai_recruitment_platform.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ResumeResponse {

    private Long id;

    private String fileName;

    private String filePath;

    private LocalDateTime uploadedAt;

    private Long candidateId;

    private String candidateName;
}