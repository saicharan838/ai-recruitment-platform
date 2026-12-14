package com.saicharan.ai_recruitment_platform.controller;


import com.saicharan.ai_recruitment_platform.dto.ApiResponse;
import com.saicharan.ai_recruitment_platform.dto.LoginRequest;
import com.saicharan.ai_recruitment_platform.dto.LoginResponseDTO;
import com.saicharan.ai_recruitment_platform.dto.RegisterRequest;
import com.saicharan.ai_recruitment_platform.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


@RestController
public class UserController {


    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }



    @PostMapping("/register")
    public ApiResponse<String> registerUser(
            @Valid @RequestBody RegisterRequest request) {


        userService.registerUser(request);


        return new ApiResponse<>(
                true,
                "User registered successfully",
                null
        );
    }



    @PostMapping("/login")
    public ApiResponse<LoginResponseDTO> loginUser(
            @Valid @RequestBody LoginRequest loginRequest) {


        return new ApiResponse<>(
                true,
                "Login successful",
                userService.loginUser(loginRequest)
        );
    }

}