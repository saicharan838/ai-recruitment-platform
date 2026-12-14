package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.ApiResponse;
import com.saicharan.ai_recruitment_platform.service.ai.JobComparisonRagService;
import com.saicharan.ai_recruitment_platform.service.ai.RagAnswerService;
import com.saicharan.ai_recruitment_platform.service.ai.RecruiterRagService;
import com.saicharan.ai_recruitment_platform.service.ai.ResumeEmbeddingService;
import com.saicharan.ai_recruitment_platform.service.ai.ResumeRagService;

import org.springframework.ai.document.Document;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class RagController {


    private final ResumeRagService resumeRagService;

    private final RagAnswerService ragAnswerService;

    private final RecruiterRagService recruiterRagService;

    private final JobComparisonRagService jobComparisonRagService;

    private final ResumeEmbeddingService resumeEmbeddingService;



    public RagController(
            ResumeRagService resumeRagService,
            RagAnswerService ragAnswerService,
            RecruiterRagService recruiterRagService,
            JobComparisonRagService jobComparisonRagService,
            ResumeEmbeddingService resumeEmbeddingService
    ) {

        this.resumeRagService = resumeRagService;
        this.ragAnswerService = ragAnswerService;
        this.recruiterRagService = recruiterRagService;
        this.jobComparisonRagService = jobComparisonRagService;
        this.resumeEmbeddingService = resumeEmbeddingService;

    }



    @GetMapping("/search")
    public ApiResponse<List<Document>> search(
            @RequestParam String query
    ) {

        return new ApiResponse<>(
                true,
                "RAG search completed successfully",
                resumeRagService.searchResume(query)
        );
    }




    @GetMapping("/candidate/rag/ask")
    public ApiResponse<String> ask(
            @RequestParam String question
    ) {

        return new ApiResponse<>(
                true,
                "RAG answer generated successfully",
                ragAnswerService.generateAnswer(question)
        );
    }




    @GetMapping("/recruiter/rag/analyze/{candidateId}")
    public ApiResponse<String> analyze(

            @PathVariable Long candidateId,

            @RequestParam String requirement

    ) {

        return new ApiResponse<>(
                true,
                "Candidate analysis completed successfully",
                recruiterRagService.analyzeCandidate(
                        candidateId,
                        requirement
                )
        );
    }




    @GetMapping("/recruiter/rag/compare/{candidateId}")
    public ApiResponse<String> compareCandidate(

            @PathVariable Long candidateId,

            @RequestParam String jobDescription

    ) {


        return new ApiResponse<>(
                true,
                "Candidate comparison completed successfully",
                jobComparisonRagService.compareCandidate(
                        candidateId,
                        jobDescription
                )
        );

    }




    @PostMapping("/embed/{resumeId}")
    public ApiResponse<String> embedResume(

            @PathVariable Long resumeId,

            @RequestParam Long candidateId,

            @RequestParam String resumeText

    ) {


        resumeEmbeddingService.storeResumeEmbedding(
                resumeId,
                candidateId,
                resumeText
        );


        return new ApiResponse<>(
                true,
                "Resume embedded successfully",
                "Resume ID : " + resumeId
        );

    }

}