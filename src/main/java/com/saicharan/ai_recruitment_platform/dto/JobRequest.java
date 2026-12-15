package com.saicharan.ai_recruitment_platform.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class JobRequest {


    @NotBlank(message = "Job title is required")
    private String title;


    @NotBlank(message = "Job description is required")
    private String description;


    @NotBlank(message = "Job location is required")
    private String location;


    @NotBlank(message = "Experience is required")
    private String experience;


    private Double salary;


    private String bond;


    private Boolean relocation;


    @NotBlank(message = "Technologies are required")
    private String technologies;


    @NotBlank(message = "Eligibility is required")
    private String eligibility;

}