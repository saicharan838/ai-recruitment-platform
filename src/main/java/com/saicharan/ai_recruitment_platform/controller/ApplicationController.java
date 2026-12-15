package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.*;
import com.saicharan.ai_recruitment_platform.entity.Application;
import com.saicharan.ai_recruitment_platform.entity.ApplicationStatus;
import com.saicharan.ai_recruitment_platform.service.ApplicationService;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/jobs")
public class ApplicationController {


    private final ApplicationService applicationService;


    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }



    @PostMapping("/{jobId}/apply")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Application> applyJob(
            @PathVariable Long jobId,
            @Valid @RequestBody ApplicationRequestDTO request
    ) {

        request.setJobId(jobId);

        return new ApiResponse<>(
                true,
                "Application submitted successfully",
                applicationService.applyJob(request)
        );
    }



    @GetMapping("/{jobId}/applicants")
    public ApiResponse<Page<ApplicantResponseDTO>> getApplicants(

            @PathVariable Long jobId,

            @RequestParam(required = false)
            ApplicationStatus status,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size

    ) {

        return new ApiResponse<>(
                true,
                "Applicants fetched successfully",
                applicationService.getApplicants(
                        jobId,
                        status,
                        page,
                        size
                )
        );
    }



    @PutMapping("/{applicationId}/status")
    public ApiResponse<Application> updateApplicationStatus(

            @PathVariable Long applicationId,

            @Valid @RequestBody ApplicationStatusUpdateRequest request

    ) {

        return new ApiResponse<>(
                true,
                "Application status updated successfully",
                applicationService.updateApplicationStatus(
                        applicationId,
                        request
                )
        );
    }



    @GetMapping("/my-applications")
    public ApiResponse<List<MyApplicationResponseDTO>> getMyApplications() {


        return new ApiResponse<>(
                true,
                "Applications fetched successfully",
                applicationService.getMyApplications()
        );
    }

}