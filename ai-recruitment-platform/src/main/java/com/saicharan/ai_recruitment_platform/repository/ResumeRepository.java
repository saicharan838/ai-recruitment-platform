package com.saicharan.ai_recruitment_platform.repository;


import com.saicharan.ai_recruitment_platform.entity.Resume;
import com.saicharan.ai_recruitment_platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    Optional<Resume> findByCandidate(User candidate);




}