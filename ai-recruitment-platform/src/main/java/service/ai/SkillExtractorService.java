package com.saicharan.ai_recruitment_platform.service.ai;

import com.saicharan.ai_recruitment_platform.entity.Skill;
import com.saicharan.ai_recruitment_platform.repository.SkillRepository;
import com.saicharan.ai_recruitment_platform.repository.ResumeSkillRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SkillExtractorService {


    private final SkillRepository skillRepository;
    private final ResumeSkillRepository resumeSkillRepository;


    public SkillExtractorService(
            SkillRepository skillRepository,
            ResumeSkillRepository resumeSkillRepository
    ) {
        this.skillRepository = skillRepository;
        this.resumeSkillRepository = resumeSkillRepository;
    }


    private final List<String> predefinedSkills = List.of(
            "java",
            "spring boot",
            "mysql",
            "hibernate",
            "aws",
            "docker",
            "git"
    );


    public List<Skill> extractSkills(String resumeText) {

        List<Skill> extractedSkills = new ArrayList<>();

        String text = resumeText.toLowerCase();


        for (String skillName : predefinedSkills) {


            if (text.contains(skillName)) {


                Skill skill = skillRepository
                        .findByName(skillName)
                        .orElseGet(() ->
                                skillRepository.save(
                                        new Skill(skillName)
                                )
                        );


                extractedSkills.add(skill);
            }
        }


        return extractedSkills;
    }
}