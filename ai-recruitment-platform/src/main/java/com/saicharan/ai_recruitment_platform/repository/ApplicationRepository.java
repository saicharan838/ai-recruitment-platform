package com.saicharan.ai_recruitment_platform.repository;

import com.saicharan.ai_recruitment_platform.entity.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository
        extends JpaRepository<Application, Long> {


    boolean existsByCandidateAndJob(
            User candidate,
            Job job
    );


    Page<Application> findByJob(
            Job job,
            Pageable pageable
    );


    Page<Application> findByJobAndStatus(
            Job job,
            ApplicationStatus status,
            Pageable pageable
    );


    List<Application> findByCandidate(User candidate);

}