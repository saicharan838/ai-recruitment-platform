package com.saicharan.ai_recruitment_platform.service;


import com.saicharan.ai_recruitment_platform.dto.JobRequest;
import com.saicharan.ai_recruitment_platform.dto.JobUpdateRequest;
import com.saicharan.ai_recruitment_platform.entity.Job;
import com.saicharan.ai_recruitment_platform.entity.JobSkill;
import com.saicharan.ai_recruitment_platform.entity.Skill;
import com.saicharan.ai_recruitment_platform.entity.User;
import com.saicharan.ai_recruitment_platform.exception.JobAccessDeniedException;
import com.saicharan.ai_recruitment_platform.exception.JobNotFoundException;
import com.saicharan.ai_recruitment_platform.exception.UserNotFoundException;
import com.saicharan.ai_recruitment_platform.repository.JobRepository;
import com.saicharan.ai_recruitment_platform.repository.JobSkillRepository;
import com.saicharan.ai_recruitment_platform.repository.SkillRepository;
import com.saicharan.ai_recruitment_platform.repository.UserRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;


@Service
public class JobService {


    private final JobRepository jobRepository;
    private final UserRepository userRepository;
    private final SkillRepository skillRepository;
    private final JobSkillRepository jobSkillRepository;


    public JobService(
            JobRepository jobRepository,
            UserRepository userRepository,
            SkillRepository skillRepository,
            JobSkillRepository jobSkillRepository
    ) {

        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
        this.skillRepository = skillRepository;
        this.jobSkillRepository = jobSkillRepository;

    }



    public List<Job> getAllJobs(){

        return jobRepository.findAll();

    }



    public Job getJobById(Long id) {

        return jobRepository.findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException("Job not found")
                );

    }





    public Job createJob(JobRequest request) {


        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();



        User recruiter = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UserNotFoundException("Recruiter not found")
                );



        Job job = Job.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .location(request.getLocation())
                .experience(request.getExperience())
                .salary(request.getSalary())
                .bond(request.getBond())
                .relocation(request.getRelocation())
                .technologies(request.getTechnologies())
                .eligibility(request.getEligibility())
                .company(recruiter.getCompany())
                .build();



        Job savedJob = jobRepository.save(job);



        // Phase 8.3
        // Convert job technologies into JobSkill mapping

        if(request.getTechnologies() != null &&
                !request.getTechnologies().isEmpty()) {


            List<String> skills =
                    Arrays.stream(request.getTechnologies().split(","))
                            .map(String::trim)
                            .toList();



            for(String skillName : skills) {


                Skill skill =
                        skillRepository.findByNameIgnoreCase(skillName)
                                .orElseGet(() -> {

                                    Skill newSkill = new Skill();

                                    newSkill.setName(
                                            skillName.toLowerCase()
                                    );

                                    return skillRepository.save(newSkill);

                                });



                JobSkill jobSkill =
                        new JobSkill(savedJob, skill);



                jobSkillRepository.save(jobSkill);

            }

        }



        return savedJob;

    }







    public Job updateJob(Long id, JobUpdateRequest request) {


        Job job = jobRepository.findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException("Job not found")
                );



        User recruiter =
                (User) SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getPrincipal();



        if(!job.getCompany().getId()
                .equals(recruiter.getCompany().getId())) {


            throw new JobAccessDeniedException(
                    "You cannot update this job"
            );

        }



        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setExperience(request.getExperience());
        job.setSalary(request.getSalary());
        job.setBond(request.getBond());
        job.setRelocation(request.getRelocation());
        job.setTechnologies(request.getTechnologies());
        job.setEligibility(request.getEligibility());


        return jobRepository.save(job);

    }







    public void deleteJob(Long id) {


        Job job = jobRepository.findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException("Job not found")
                );



        User recruiter =
                (User) SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getPrincipal();



        if(!job.getCompany().getId()
                .equals(recruiter.getCompany().getId())) {


            throw new JobAccessDeniedException(
                    "You cannot delete this job"
            );

        }



        jobRepository.delete(job);

    }


}