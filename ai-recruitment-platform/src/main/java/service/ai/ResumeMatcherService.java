package com.saicharan.ai_recruitment_platform.service.ai;


import com.saicharan.ai_recruitment_platform.dto.ResumeMatchResponse;
import com.saicharan.ai_recruitment_platform.entity.JobSkill;
import com.saicharan.ai_recruitment_platform.entity.ResumeSkill;
import com.saicharan.ai_recruitment_platform.repository.JobSkillRepository;
import com.saicharan.ai_recruitment_platform.repository.ResumeSkillRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ResumeMatcherService {


    private final ResumeSkillRepository resumeSkillRepository;
    private final JobSkillRepository jobSkillRepository;
    private final ChatClient chatClient;


    public ResumeMatcherService(
            ResumeSkillRepository resumeSkillRepository,
            JobSkillRepository jobSkillRepository,
            ChatClient.Builder builder
    ) {

        this.resumeSkillRepository = resumeSkillRepository;
        this.jobSkillRepository = jobSkillRepository;
        this.chatClient = builder.build();

    }



    public ResumeMatchResponse calculateMatchScore(
            Long resumeId,
            Long jobId
    ) {


        List<ResumeSkill> resumeSkills =
                resumeSkillRepository.findByResumeId(resumeId);


        List<JobSkill> jobSkills =
                jobSkillRepository.findByJobId(jobId);
        System.out.println("Received Resume ID: " + resumeId);
        System.out.println("Received Job ID: " + jobId);



        if (jobSkills.isEmpty()) {

            return new ResumeMatchResponse(
                    0.0,
                    "No job skills available"
            );

        }



        long matchedSkills = 0;



        for (JobSkill jobSkill : jobSkills) {


            String jobSkillName =
                    jobSkill.getSkill()
                            .getName();



            for (ResumeSkill resumeSkill : resumeSkills) {


                String resumeSkillName =
                        resumeSkill.getSkill()
                                .getName();



                System.out.println(
                        "RESUME => ["
                                + resumeSkillName
                                + "] length="
                                + resumeSkillName.length()
                );


                System.out.println(
                        "JOB => ["
                                + jobSkillName
                                + "] length="
                                + jobSkillName.length()
                );


                System.out.println(
                        "EQUALS CHECK => "
                                + resumeSkillName.equalsIgnoreCase(jobSkillName)
                );


                if (resumeSkillName.trim()
                        .equalsIgnoreCase(
                                jobSkillName.trim()
                        )) {

                    matchedSkills++;
                    break;

                }

            }

        }



        System.out.println(
                "Matched Skills Count: "
                        + matchedSkills
        );


        System.out.println(
                "Total Job Skills: "
                        + jobSkills.size()
        );



        double score =
                (matchedSkills * 100.0)
                        / jobSkills.size();



        List<String> resumeSkillNames =
                resumeSkills.stream()
                        .map(skill ->
                                skill.getSkill().getName()
                        )
                        .toList();



        List<String> jobSkillNames =
                jobSkills.stream()
                        .map(skill ->
                                skill.getSkill().getName()
                        )
                        .toList();



        String prompt = """
                You are an ATS recruitment assistant.

                Candidate skills:
                %s

                Job required skills:
                %s

                Match score:
                %.2f

                Explain:
                1. Candidate strengths
                2. Missing skills
                3. Hiring recommendation
                """
                .formatted(
                        resumeSkillNames,
                        jobSkillNames,
                        score
                );



        String aiFeedback =
                chatClient
                        .prompt(prompt)
                        .call()
                        .content();



        return new ResumeMatchResponse(
                score,
                aiFeedback
        );

    }

}