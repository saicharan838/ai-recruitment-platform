package com.saicharan.ai_recruitment_platform.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "resume_skills")
public class ResumeSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "resume_id", nullable = false)
    private Resume resume;


    @ManyToOne
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;


    public ResumeSkill() {
    }


    public ResumeSkill(Resume resume, Skill skill) {
        this.resume = resume;
        this.skill = skill;
    }


    public Long getId() {
        return id;
    }


    public Resume getResume() {
        return resume;
    }


    public Skill getSkill() {
        return skill;
    }


    public void setResume(Resume resume) {
        this.resume = resume;
    }


    public void setSkill(Skill skill) {
        this.skill = skill;
    }
}