package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.ApiResponse;
import com.saicharan.ai_recruitment_platform.service.ai.InterviewQuestionGeneratorService;
import com.saicharan.ai_recruitment_platform.service.ai.OllamaTestService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/ai")
public class AITestController {


    private final OllamaTestService ollamaTestService;

    private final InterviewQuestionGeneratorService interviewQuestionGeneratorService;


    public AITestController(
            OllamaTestService ollamaTestService,
            InterviewQuestionGeneratorService interviewQuestionGeneratorService
    ){

        this.ollamaTestService = ollamaTestService;
        this.interviewQuestionGeneratorService = interviewQuestionGeneratorService;

    }



    @GetMapping("/test")
    public ApiResponse<String> testAI(){

        return new ApiResponse<>(
                true,
                "AI test completed successfully",
                ollamaTestService.askAI(
                        "Generate 3 Java backend interview questions"
                )
        );

    }



    @GetMapping("/generate/{id}")
    public ApiResponse<String> generateQuestions(
            @PathVariable Long id
    ){

        String response =
                interviewQuestionGeneratorService.generateQuestions(id);

        return new ApiResponse<>(
                true,
                "AI interview questions generated successfully",
                response
        );

    }

}