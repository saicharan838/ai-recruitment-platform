package com.saicharan.ai_recruitment_platform.dto;

import com.saicharan.ai_recruitment_platform.entity.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicantResponseDTO {

    private String candidateName;

    private String email;

    private String phone;

    private ApplicationStatus status;

    private LocalDateTime appliedDate;

}