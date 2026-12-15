
package com.saicharan.ai_recruitment_platform.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobUpdateRequest {

    private String title;

    private String description;

    private String location;

    private String experience;

    private Double salary;

    private String bond;

    private Boolean relocation;

    private String technologies;

    private String eligibility;

}
