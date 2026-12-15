package com.saicharan.ai_recruitment_platform.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Entity
@Getter
@Setter
public class InterviewAnswer {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @Column(columnDefinition = "TEXT")
    private String answerText;



    private Double score;



    @Column(columnDefinition = "TEXT")
    private String aiFeedback;



    private LocalDateTime submittedAt;



    @ManyToOne
    @JoinColumn(name = "interview_question_id")
    private InterviewQuestion interviewQuestion;



    @ManyToOne
    @JoinColumn(name = "interview_round_id")
    private InterviewRound interviewRound;



    @ManyToOne
    @JoinColumn(name = "candidate_id")
    private User candidate;



    @PrePersist
    public void prePersist() {

        submittedAt = LocalDateTime.now();

    }

}