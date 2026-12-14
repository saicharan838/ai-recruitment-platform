package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.ApiResponse;
import com.saicharan.ai_recruitment_platform.dto.RecruiterRequest;
import com.saicharan.ai_recruitment_platform.entity.User;
import com.saicharan.ai_recruitment_platform.service.RecruiterService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/admin")
public class AdminRecruiterController {


    private final RecruiterService recruiterService;


    public AdminRecruiterController(RecruiterService recruiterService) {
        this.recruiterService = recruiterService;
    }


    @PostMapping("/recruiters")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<User> createRecruiter(
            @Valid @RequestBody RecruiterRequest request
    ) {

        return new ApiResponse<>(
                true,
                "Recruiter created successfully",
                recruiterService.createRecruiter(request)
        );

    }

}