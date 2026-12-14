package com.saicharan.ai_recruitment_platform.dto;


import com.saicharan.ai_recruitment_platform.entity.CompanyType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class CompanyRequest {


    @NotBlank(message = "Company name is required")
    private String name;


    private String description;


    private String location;


    private String registrationNumber;


    @NotNull(message = "Company type is required")
    private CompanyType companyType;

}