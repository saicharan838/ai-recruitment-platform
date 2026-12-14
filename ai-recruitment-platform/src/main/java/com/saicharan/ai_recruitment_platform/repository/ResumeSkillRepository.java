package com.saicharan.ai_recruitment_platform.repository;

import com.saicharan.ai_recruitment_platform.entity.ResumeSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import com.saicharan.ai_recruitment_platform.entity.Resume;
import com.saicharan.ai_recruitment_platform.entity.Resume;

public interface ResumeSkillRepository extends JpaRepository<ResumeSkill, Long> {




    List<ResumeSkill> findByResumeId(Long resumeId);

}