package com.saicharan.ai_recruitment_platform.dto;


import com.saicharan.ai_recruitment_platform.entity.ApplicationStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ApplicationStatusUpdateRequest {


    @NotNull(message = "Application status is required")
    private ApplicationStatus status;

}