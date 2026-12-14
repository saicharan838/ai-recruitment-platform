package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.ApiResponse;
import com.saicharan.ai_recruitment_platform.dto.JobRequest;
import com.saicharan.ai_recruitment_platform.dto.JobUpdateRequest;
import com.saicharan.ai_recruitment_platform.entity.Job;
import com.saicharan.ai_recruitment_platform.service.JobService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/jobs")
public class JobController {


    private final JobService jobService;


    public JobController(JobService jobService) {

        this.jobService = jobService;

    }


    @GetMapping
    public ApiResponse<List<Job>> getAllJobs(){

        return new ApiResponse<>(
                true,
                "Jobs fetched successfully",
                jobService.getAllJobs()
        );

    }



    @GetMapping("/{id}")
    public ApiResponse<Job> getJobById(
            @PathVariable Long id
    ) {

        return new ApiResponse<>(
                true,
                "Job fetched successfully",
                jobService.getJobById(id)
        );

    }



    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Job> createJob(
            @Valid @RequestBody JobRequest request
    ) {

        return new ApiResponse<>(
                true,
                "Job created successfully",
                jobService.createJob(request)
        );

    }



    @PutMapping("/{id}")
    public Job updateJob(
            @PathVariable Long id,
            @RequestBody JobUpdateRequest request
    ) {

        return jobService.updateJob(id, request);

    }



    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteJob(
            @PathVariable Long id
    ) {

        jobService.deleteJob(id);

    }

}