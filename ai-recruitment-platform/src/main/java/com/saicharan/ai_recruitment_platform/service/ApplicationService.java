package com.saicharan.ai_recruitment_platform.service;

import com.saicharan.ai_recruitment_platform.dto.*;
import com.saicharan.ai_recruitment_platform.entity.*;
import com.saicharan.ai_recruitment_platform.exception.ApplicationNotFoundException;
import com.saicharan.ai_recruitment_platform.repository.ApplicationRepository;
import com.saicharan.ai_recruitment_platform.repository.JobRepository;
import com.saicharan.ai_recruitment_platform.repository.ResumeRepository;
import org.springframework.data.domain.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.saicharan.ai_recruitment_platform.service.ai.ResumeMatcherService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final ResumeRepository resumeRepository;
    private final ResumeMatcherService resumeMatcherService;


    public ApplicationService(
            ApplicationRepository applicationRepository,
            JobRepository jobRepository,
            ResumeRepository resumeRepository,
            ResumeMatcherService resumeMatcherService
    ) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.resumeRepository = resumeRepository;
        this.resumeMatcherService = resumeMatcherService;
    }


    // Candidate applies for job
    public Application applyJob(ApplicationRequestDTO request) {


        Job job = jobRepository.findById(request.getJobId())
                .orElseThrow(() ->
                        new RuntimeException("Job not found")
                );


        User candidate =
                (User) SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getPrincipal();



        Resume resume = resumeRepository.findById(request.getResumeId())
                .orElseThrow(() ->
                        new RuntimeException("Resume not found")
                );


        // Check resume belongs to logged-in candidate
        if(!resume.getCandidate().getId()
                .equals(candidate.getId())) {

            throw new RuntimeException(
                    "You cannot use this resume"
            );
        }



        // Prevent duplicate application
        if(applicationRepository
                .existsByCandidateAndJob(candidate, job)) {

            throw new RuntimeException(
                    "Already applied for this job"
            );
        }



        ResumeMatchResponse matchResponse =
                resumeMatcherService.calculateMatchScore(
                        resume.getId(),
                        job.getId()
                );

        Application application = Application.builder()
                .candidate(candidate)
                .job(job)
                .resume(resume)
                .status(ApplicationStatus.APPLIED)
                .matchScore(matchResponse.getMatchScore())
                .appliedDate(LocalDateTime.now())
                .build();



        return applicationRepository.save(application);

    }



    // Recruiter views applicants
    public Page<ApplicantResponseDTO> getApplicants(
            Long jobId,
            ApplicationStatus status,
            int page,
            int size
    ) {


        Job job = jobRepository.findById(jobId)
                .orElseThrow(() ->
                        new RuntimeException("Job not found")
                );



        User recruiter =
                (User) SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getPrincipal();



        if(!job.getCompany().getId()
                .equals(recruiter.getCompany().getId())) {

            throw new RuntimeException(
                    "You cannot view applicants for this job"
            );
        }



        Pageable pageable =
                PageRequest.of(page, size);



        Page<Application> applications;


        if(status != null){

            applications =
                    applicationRepository.findByJobAndStatus(
                            job,
                            status,
                            pageable
                    );

        }
        else {

            applications =
                    applicationRepository.findByJob(
                            job,
                            pageable
                    );
        }



        return applications.map(application ->
                new ApplicantResponseDTO(
                        application.getCandidate().getName(),
                        application.getCandidate().getEmail(),
                        application.getCandidate().getPhone(),
                        application.getStatus(),
                        application.getAppliedDate()
                )
        );
    }



    // Recruiter updates application status
    public Application updateApplicationStatus(
            Long applicationId,
            ApplicationStatusUpdateRequest request
    ) {


        Application application =
                applicationRepository.findById(applicationId)
                        .orElseThrow(() ->
                                new ApplicationNotFoundException("Application not found")
                        );




        User recruiter =
                (User) SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getPrincipal();



        if(!application.getJob().getCompany().getId()
                .equals(recruiter.getCompany().getId())) {

            throw new RuntimeException(
                    "You cannot update this application"
            );
        }



        application.setStatus(request.getStatus());


        return applicationRepository.save(application);

    }



    // Candidate views own applications
    public List<MyApplicationResponseDTO> getMyApplications(){


        User candidate =
                (User) SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getPrincipal();



        List<Application> applications =
                applicationRepository.findByCandidate(candidate);



        return applications.stream()
                .map(application ->
                        new MyApplicationResponseDTO(
                                application.getJob().getTitle(),

                                application.getJob()
                                        .getCompany()
                                        .getName(),

                                application.getStatus(),

                                application.getAppliedDate()
                        )
                )
                .toList();

    }

}