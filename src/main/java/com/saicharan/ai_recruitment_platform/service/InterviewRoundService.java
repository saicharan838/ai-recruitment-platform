package com.saicharan.ai_recruitment_platform.service;


import com.saicharan.ai_recruitment_platform.dto.InterviewRoundRequest;
import com.saicharan.ai_recruitment_platform.entity.Application;
import com.saicharan.ai_recruitment_platform.entity.InterviewRound;
import com.saicharan.ai_recruitment_platform.entity.InterviewStatus;
import com.saicharan.ai_recruitment_platform.entity.User;
import com.saicharan.ai_recruitment_platform.exception.ApplicationNotFoundException;
import com.saicharan.ai_recruitment_platform.exception.JobAccessDeniedException;
import com.saicharan.ai_recruitment_platform.exception.UserNotFoundException;
import com.saicharan.ai_recruitment_platform.repository.ApplicationRepository;
import com.saicharan.ai_recruitment_platform.repository.InterviewRoundRepository;
import com.saicharan.ai_recruitment_platform.repository.UserRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;


@Service
public class InterviewRoundService {


    private final InterviewRoundRepository interviewRoundRepository;

    private final ApplicationRepository applicationRepository;

    private final UserRepository userRepository;



    public InterviewRoundService(
            InterviewRoundRepository interviewRoundRepository,
            ApplicationRepository applicationRepository,
            UserRepository userRepository
    ) {

        this.interviewRoundRepository = interviewRoundRepository;
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;

    }



    public InterviewRound createInterviewRound(
            InterviewRoundRequest request
    ) {


        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();



        User recruiter = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "Recruiter not found"
                        )
                );



        Application application =
                applicationRepository.findById(
                                request.getApplicationId()
                        )
                        .orElseThrow(() ->
                                new ApplicationNotFoundException(
                                        "Application not found"
                                )
                        );



        if (!application.getJob()
                .getCompany()
                .getId()
                .equals(recruiter.getCompany().getId())) {


            throw new JobAccessDeniedException(
                    "You cannot create interview for this application"
            );

        }



        InterviewRound interviewRound =
                InterviewRound.builder()
                        .application(application)
                        .recruiter(recruiter)
                        .roundName(request.getRoundName())
                        .scheduledAt(request.getScheduledAt())
                        .durationMinutes(request.getDurationMinutes())
                        .status(InterviewStatus.SCHEDULED)
                        .build();



        return interviewRoundRepository.save(interviewRound);

    }

}
