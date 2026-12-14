package com.saicharan.ai_recruitment_platform.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class InterviewQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;




    @Column(columnDefinition = "TEXT")
    private String questionText;


    private String category;


    private String difficulty;


    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;


    @ManyToOne
    private InterviewRound interviewRound;


    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }

}