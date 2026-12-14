package com.saicharan.ai_recruitment_platform.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String title;

    private String description;

    private String location;

    private String experience;

    private Double salary;

    private String bond;

    private Boolean relocation;

    private String technologies;

    private String eligibility;


    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

}