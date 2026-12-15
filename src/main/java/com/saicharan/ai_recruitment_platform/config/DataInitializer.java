package com.saicharan.ai_recruitment_platform.config;

import com.saicharan.ai_recruitment_platform.entity.Role;
import com.saicharan.ai_recruitment_platform.entity.User;
import com.saicharan.ai_recruitment_platform.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void createUsers() {

        if (!userRepository.existsByRole(Role.ADMIN)) {

            User admin = User.builder()
                    .name("System Admin")
                    .email("admin@airecruitment.com")
                    .password(passwordEncoder.encode("Admin@123"))
                    .role(Role.ADMIN)
                    .build();

            userRepository.save(admin);

            System.out.println("Admin created");
        }

        if (userRepository.findByEmail("testcandidate@gmail.com").isEmpty()) {

            User candidate = User.builder()
                    .name("Test Candidate")
                    .email("testcandidate@gmail.com")
                    .password(passwordEncoder.encode("Candidate@123"))
                    .role(Role.CANDIDATE)
                    .build();

            userRepository.save(candidate);

            System.out.println("Candidate created");
        }

        if (userRepository.findByEmail("recruiter@gmail.com").isEmpty()) {

            User recruiter = User.builder()
                    .name("Test Recruiter")
                    .email("recruiter@gmail.com")
                    .password(passwordEncoder.encode("Recruiter@123"))
                    .role(Role.RECRUITER)
                    .build();

            userRepository.save(recruiter);

            System.out.println("Recruiter created");

        } else {

            User recruiter = userRepository.findByEmail("recruiter@gmail.com")
                    .get();

            recruiter.setPassword(
                    passwordEncoder.encode("Recruiter@123")
            );

            userRepository.save(recruiter);

            System.out.println("Recruiter password updated");
        }
    }
}