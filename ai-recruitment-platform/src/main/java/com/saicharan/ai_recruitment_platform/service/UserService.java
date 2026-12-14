package com.saicharan.ai_recruitment_platform.service;

import com.saicharan.ai_recruitment_platform.dto.LoginRequest;
import com.saicharan.ai_recruitment_platform.dto.LoginResponseDTO;
import com.saicharan.ai_recruitment_platform.dto.RegisterRequest;
import com.saicharan.ai_recruitment_platform.dto.UserResponseDTO;
import com.saicharan.ai_recruitment_platform.entity.Role;
import com.saicharan.ai_recruitment_platform.entity.User;
import com.saicharan.ai_recruitment_platform.exception.InvalidCredentialsException;
import com.saicharan.ai_recruitment_platform.exception.UserAlreadyExistsException;
import com.saicharan.ai_recruitment_platform.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.saicharan.ai_recruitment_platform.exception.UserNotFoundException;
import com.saicharan.ai_recruitment_platform.security.JwtService;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;




    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       com.saicharan.ai_recruitment_platform.security.JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;

    }


    public UserResponseDTO registerUser(RegisterRequest request) {
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .phone(request.getPhone())
                .role(Role.CANDIDATE)
                .build();


        if(userRepository.findByEmail(user.getEmail()).isPresent()) {

            throw new UserAlreadyExistsException(
                    "Email already registered"
            );
        }



        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );



        User savedUser = userRepository.save(user);

        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole().name()
        );
    }
    public LoginResponseDTO loginUser(LoginRequest loginRequest) {

        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() ->
                        new UserNotFoundException("User not found")
                );
        boolean passwordMatches = passwordEncoder.matches(
                loginRequest.getPassword(),
                user.getPassword()
        );


        if(!passwordMatches){


            throw new InvalidCredentialsException("Invalid email or password");

        }
        String token = jwtService.generateToken(user);
        return new LoginResponseDTO(
                token,
                new UserResponseDTO(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole().name()
                )
        );



    }

}