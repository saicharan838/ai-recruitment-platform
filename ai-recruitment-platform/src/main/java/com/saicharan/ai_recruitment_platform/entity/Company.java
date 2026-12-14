package com.saicharan.ai_recruitment_platform.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;


@Entity
@Table(name = "companies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Company {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String name;


    private String description;


    @Enumerated(EnumType.STRING)
    private CompanyType companyType;


    private String website;


    private String location;


    private String registrationNumber;


    private boolean verified;


    private LocalDateTime createdAt;
    private boolean governmentApproved;

    @OneToMany(mappedBy = "company")
    private List<User> recruiters;

}