package com.saicharan.ai_recruitment_platform.service.ai.rag.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "rag_documents")
@Data
public class DocumentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String content;

    private String documentType;

    private Long referenceId;
}