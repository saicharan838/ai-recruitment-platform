package com.saicharan.ai_recruitment_platform.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ApplicationRequestDTO {


    @NotNull(message = "Job id is required")
    private Long jobId;


    @NotNull(message = "Resume id is required")
    private Long resumeId;

}