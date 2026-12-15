package com.saicharan.ai_recruitment_platform.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;


    private Double matchScore;


    private LocalDateTime appliedDate;


    @ManyToOne
    private Resume resume;


    @ManyToOne
    private User candidate;


    @ManyToOne
    private Job job;


    public Double getMatchScore() {
        return matchScore;
    }


    public void setMatchScore(Double matchScore) {
        this.matchScore = matchScore;
    }





}