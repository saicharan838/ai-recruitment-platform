package com.saicharan.ai_recruitment_platform.service.ai.rag.repository;

import com.saicharan.ai_recruitment_platform.service.ai.rag.entity.DocumentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepository extends JpaRepository<DocumentEntity, Long> {

}