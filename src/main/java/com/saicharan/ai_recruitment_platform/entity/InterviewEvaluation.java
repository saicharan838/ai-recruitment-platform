package com.saicharan.ai_recruitment_platform.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class InterviewEvaluation {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Integer score;


    @Column(columnDefinition = "TEXT")
    private String strengths;


    @Column(columnDefinition = "TEXT")
    private String improvements;


    @Column(columnDefinition = "TEXT")
    private String feedback;


    private LocalDateTime evaluatedAt;


    @OneToOne
    @JoinColumn(name = "interview_answer_id")
    private InterviewAnswer interviewAnswer;


    @PrePersist
    public void prePersist() {
        evaluatedAt = LocalDateTime.now();
    }
}