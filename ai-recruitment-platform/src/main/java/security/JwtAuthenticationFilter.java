package com.saicharan.ai_recruitment_platform.security;


import com.saicharan.ai_recruitment_platform.entity.User;
import com.saicharan.ai_recruitment_platform.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    private final com.saicharan.ai_recruitment_platform.security.JwtService jwtService;
    private final UserRepository userRepository;


    public JwtAuthenticationFilter(com.saicharan.ai_recruitment_platform.security.JwtService jwtService,
                                   UserRepository userRepository) {

        this.jwtService = jwtService;
        this.userRepository = userRepository;

    }


    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {


        String authHeader = request.getHeader("Authorization");
        System.out.println(authHeader);


        // No token or invalid header format
        if(authHeader == null || !authHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);
            return;

        }


        // Remove "Bearer " and get only JWT token
        String token = authHeader.substring(7);


        // Extract email from JWT payload
        String email = jwtService.extractEmail(token);


        // Find user from database
        User user = userRepository.findByEmail(email)
                .orElse(null);


        // Validate token and authenticate user
        if(user != null && jwtService.validateToken(token, user)) {



            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(
                            user,
                            null,
                            user.getAuthorities()
                    );


            SecurityContextHolder
                    .getContext()
                    .setAuthentication(authentication);
            System.out.println("AUTHENTICATED USER = " + user.getEmail());
            System.out.println("ROLE = " + user.getRole());
            System.out.println("AUTHORITIES = " + user.getAuthorities());

        }


        // Continue request
        filterChain.doFilter(request, response);

    }

}