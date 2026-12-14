package com.saicharan.ai_recruitment_platform.dto;




import com.saicharan.ai_recruitment_platform.entity.ApplicationStatus;
import lombok.*;

import java.time.LocalDateTime;


    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public class MyApplicationResponseDTO {

        private String jobTitle;

        private String companyName;

        private ApplicationStatus status;

        private LocalDateTime appliedDate;

    }

