package com.saicharan.ai_recruitment_platform.repository;

import com.saicharan.ai_recruitment_platform.entity.InterviewEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InterviewEvaluationRepository
        extends JpaRepository<InterviewEvaluation, Long> {


}