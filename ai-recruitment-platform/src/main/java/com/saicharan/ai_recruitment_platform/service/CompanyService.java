package com.saicharan.ai_recruitment_platform.service;

import com.saicharan.ai_recruitment_platform.dto.CompanyRequest;
import com.saicharan.ai_recruitment_platform.entity.Company;
import com.saicharan.ai_recruitment_platform.entity.User;
import com.saicharan.ai_recruitment_platform.repository.CompanyRepository;
import com.saicharan.ai_recruitment_platform.repository.UserRepository;
import org.springframework.stereotype.Service;


@Service
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;


    public CompanyService(
            CompanyRepository companyRepository,
            UserRepository userRepository
    ) {
        this.companyRepository = companyRepository;
        this.userRepository = userRepository;
    }


    public Company createCompany(CompanyRequest request) {

        Company company = Company.builder()
                .name(request.getName())
                .description(request.getDescription())
                .location(request.getLocation())
                .registrationNumber(request.getRegistrationNumber())
                .companyType(request.getCompanyType())
                .governmentApproved(false)
                .build();

        return companyRepository.save(company);
    }


    public User assignRecruiter(
            Long companyId,
            Long recruiterId
    ) {

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() ->
                        new RuntimeException("Company not found")
                );


        User recruiter = userRepository.findById(recruiterId)
                .orElseThrow(() ->
                        new RuntimeException("Recruiter not found")
                );


        recruiter.setCompany(company);

        return userRepository.save(recruiter);
    }
}