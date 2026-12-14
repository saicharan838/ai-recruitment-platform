package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.ApiResponse;
import com.saicharan.ai_recruitment_platform.dto.ResumeMatchResponse;
import com.saicharan.ai_recruitment_platform.service.ai.ResumeMatcherService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/ai")
public class ResumeMatcherController {


    private final ResumeMatcherService resumeMatcherService;


    public ResumeMatcherController(
            ResumeMatcherService resumeMatcherService
    ) {
        this.resumeMatcherService = resumeMatcherService;
    }


    @GetMapping("/match")
    public ApiResponse<ResumeMatchResponse> matchResumeWithJob(
            @RequestParam Long resumeId,
            @RequestParam Long jobId
    ) {


        return new ApiResponse<>(
                true,
                "Resume match calculated successfully",
                resumeMatcherService.calculateMatchScore(
                        resumeId,
                        jobId
                )
        );

    }

}