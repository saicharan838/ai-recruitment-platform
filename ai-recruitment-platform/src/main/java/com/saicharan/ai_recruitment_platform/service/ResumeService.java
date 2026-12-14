package com.saicharan.ai_recruitment_platform.service;

import com.saicharan.ai_recruitment_platform.dto.ResumeResponse;
import com.saicharan.ai_recruitment_platform.entity.Resume;
import com.saicharan.ai_recruitment_platform.entity.ResumeSkill;
import com.saicharan.ai_recruitment_platform.entity.Skill;
import com.saicharan.ai_recruitment_platform.entity.User;
import com.saicharan.ai_recruitment_platform.repository.ResumeRepository;
import com.saicharan.ai_recruitment_platform.repository.ResumeSkillRepository;
import com.saicharan.ai_recruitment_platform.repository.UserRepository;
import com.saicharan.ai_recruitment_platform.service.ai.ResumeEmbeddingService;
import com.saicharan.ai_recruitment_platform.service.ai.ResumeParserService;
import com.saicharan.ai_recruitment_platform.service.ai.SkillExtractorService;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
public class ResumeService {


    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;
    private final ResumeParserService resumeParserService;
    private final SkillExtractorService skillExtractorService;
    private final ResumeSkillRepository resumeSkillRepository;

    // Phase 8.5 RAG
    private final ResumeEmbeddingService resumeEmbeddingService;


    private final String uploadDir = "uploads/resumes/";


    public ResumeService(
            ResumeRepository resumeRepository,
            UserRepository userRepository,
            ResumeParserService resumeParserService,
            SkillExtractorService skillExtractorService,
            ResumeSkillRepository resumeSkillRepository,
            ResumeEmbeddingService resumeEmbeddingService
    ) {
        this.resumeRepository = resumeRepository;
        this.userRepository = userRepository;
        this.resumeParserService = resumeParserService;
        this.skillExtractorService = skillExtractorService;
        this.resumeSkillRepository = resumeSkillRepository;
        this.resumeEmbeddingService = resumeEmbeddingService;
    }



    public ResumeResponse uploadResume(MultipartFile file) {


        if(file.isEmpty()) {
            throw new RuntimeException("File is empty");
        }


        if(!file.getContentType().equals("application/pdf")) {
            throw new RuntimeException("Only PDF files are allowed");
        }


        try {


            Path uploadPath = Paths.get(uploadDir);


            if(!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }


            String originalFileName = file.getOriginalFilename();


            String uniqueFileName =
                    UUID.randomUUID()
                            + "_"
                            + originalFileName;



            Path filePath = uploadPath.resolve(uniqueFileName);



            Files.copy(
                    file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING
            );



            String extractedText =
                    resumeParserService.extractText(filePath.toFile());



            Authentication authentication =
                    SecurityContextHolder
                            .getContext()
                            .getAuthentication();



            String email = authentication.getName();



            User candidate =
                    userRepository.findByEmail(email)
                            .orElseThrow(
                                    () -> new RuntimeException("User not found")
                            );







            Resume resume;

            var existingResume = resumeRepository.findByCandidate(candidate);

            if(existingResume.isPresent()) {

                resume = existingResume.get();

                resume.setFileName(originalFileName);
                resume.setFilePath(filePath.toString());
                resume.setExtractedText(extractedText);
                resume.setUploadedAt(LocalDateTime.now());

            }
            else {

                resume = Resume.builder()
                        .fileName(originalFileName)
                        .filePath(filePath.toString())
                        .extractedText(extractedText)
                        .uploadedAt(LocalDateTime.now())
                        .candidate(candidate)
                        .build();
            }



            Resume savedResume = resumeRepository.save(resume);




            resumeEmbeddingService.storeResumeEmbedding(
                    savedResume.getId(),
                    candidate.getId(),
                    extractedText
            );



            // Phase 8.2: Extract skills from resume text

            List<Skill> extractedSkills =
                    skillExtractorService.extractSkills(extractedText);



            // Save Resume-Skill mapping

            for(Skill skill : extractedSkills) {

                ResumeSkill resumeSkill =
                        new ResumeSkill(savedResume, skill);

                resumeSkillRepository.save(resumeSkill);
            }



            return new ResumeResponse(
                    savedResume.getId(),
                    savedResume.getFileName(),
                    savedResume.getFilePath(),
                    savedResume.getUploadedAt(),
                    savedResume.getCandidate().getId(),
                    savedResume.getCandidate().getName()
            );



        } catch (IOException e) {

            throw new RuntimeException("Failed to store resume");

        }

    }

}