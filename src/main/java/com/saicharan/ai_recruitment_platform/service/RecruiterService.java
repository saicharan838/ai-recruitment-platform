package com.saicharan.ai_recruitment_platform.service;

import com.saicharan.ai_recruitment_platform.dto.RecruiterRequest;
import com.saicharan.ai_recruitment_platform.entity.Company;
import com.saicharan.ai_recruitment_platform.entity.Role;
import com.saicharan.ai_recruitment_platform.entity.User;
import com.saicharan.ai_recruitment_platform.repository.CompanyRepository;
import com.saicharan.ai_recruitment_platform.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RecruiterService {
    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;

    public RecruiterService(UserRepository userRepository,
                            CompanyRepository companyRepository,
                            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public User createRecruiter(RecruiterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        User recruiter = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role(Role.RECRUITER)
                .company(company)
                .build();

        return userRepository.save(recruiter);
    }
}
