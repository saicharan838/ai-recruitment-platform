package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.ApiResponse;
import com.saicharan.ai_recruitment_platform.dto.LoginRequest;
import com.saicharan.ai_recruitment_platform.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
public class AuthController {


    private final AuthService authService;


    public AuthController(AuthService authService) {

        this.authService = authService;

    }


    @PostMapping("/login")
    public ApiResponse<String> login(
            @Valid @RequestBody LoginRequest loginRequest
    ){

        return new ApiResponse<>(
                true,
                "Login successful",
                authService.login(loginRequest)
        );

    }

}