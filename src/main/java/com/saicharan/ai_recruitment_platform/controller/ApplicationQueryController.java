package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.MyApplicationResponseDTO;
import com.saicharan.ai_recruitment_platform.service.ApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/applications")
public class ApplicationQueryController {


    private final ApplicationService applicationService;


    public ApplicationQueryController(
            ApplicationService applicationService
    ) {
        this.applicationService = applicationService;
    }


    @GetMapping("/my")
    public List<MyApplicationResponseDTO> getMyApplications(){

        return applicationService.getMyApplications();

    }

}