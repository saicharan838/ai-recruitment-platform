package com.saicharan.ai_recruitment_platform.dto;


import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InterviewRoundRequest {


    @NotNull(message = "Application id is required")
    private Long applicationId;


    @NotBlank(message = "Round name is required")
    private String roundName;


    @NotNull(message = "Interview schedule is required")
    @Future(message = "Interview date must be in the future")
    private LocalDateTime scheduledAt;


    @NotNull(message = "Duration is required")
    private Integer durationMinutes;

}