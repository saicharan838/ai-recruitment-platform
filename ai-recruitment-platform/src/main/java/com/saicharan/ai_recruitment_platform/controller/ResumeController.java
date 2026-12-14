package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.ApiResponse;
import com.saicharan.ai_recruitment_platform.dto.ResumeResponse;
import com.saicharan.ai_recruitment_platform.service.ResumeService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/candidates")
public class ResumeController {


    private final ResumeService resumeService;


    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }


    @PostMapping("/resume")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ResumeResponse> uploadResume(
            @RequestParam("file") MultipartFile file
    )
    {

        System.out.println("RESUME CONTROLLER HIT");

        return new ApiResponse<>(
                true,
                "Resume uploaded successfully",
                resumeService.uploadResume(file)
        );

    }

}