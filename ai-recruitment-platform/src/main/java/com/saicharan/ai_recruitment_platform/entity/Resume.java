package com.saicharan.ai_recruitment_platform.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "resumes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resume {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String filePath;

    private LocalDateTime uploadedAt;


    @Column(columnDefinition = "TEXT")
    private String extractedText;

    @OneToOne
    @JoinColumn(name = "candidate_id")
    private User candidate;




}
