package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.ApiResponse;
import com.saicharan.ai_recruitment_platform.dto.CompanyRequest;
import com.saicharan.ai_recruitment_platform.entity.Company;
import com.saicharan.ai_recruitment_platform.entity.User;
import com.saicharan.ai_recruitment_platform.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/companies")
public class CompanyController {


    private final CompanyService companyService;


    public CompanyController(CompanyService companyService) {

        this.companyService = companyService;

    }


    @PostMapping
    public ResponseEntity<ApiResponse<Company>> createCompany(
            @Valid @RequestBody CompanyRequest request
    ){

        Company company = companyService.createCompany(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Company created successfully",
                        company
                )
        );

    }


    @PutMapping("/{companyId}/recruiters/{recruiterId}")
    public ResponseEntity<ApiResponse<User>> assignRecruiter(
            @PathVariable Long companyId,
            @PathVariable Long recruiterId
    ) {

        User user = companyService.assignRecruiter(companyId, recruiterId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Recruiter assigned successfully",
                        user
                )
        );
    }

}