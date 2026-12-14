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
public class InterviewRound {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String roundName;


    private LocalDateTime scheduledAt;


    private Integer durationMinutes;


    @Enumerated(EnumType.STRING)
    private InterviewStatus status;


    @ManyToOne
    private Application application;


    @ManyToOne
    private User recruiter;

}