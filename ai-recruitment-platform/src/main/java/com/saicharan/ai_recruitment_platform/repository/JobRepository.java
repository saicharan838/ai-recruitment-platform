package com.saicharan.ai_recruitment_platform.repository;

import com.saicharan.ai_recruitment_platform.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job,Long> {

}