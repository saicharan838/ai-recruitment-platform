package com.saicharan.ai_recruitment_platform.config;

import com.saicharan.ai_recruitment_platform.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/auth/register",
                                "/auth/login"
                        )
                        .permitAll()


                        .requestMatchers(
                                HttpMethod.GET,
                                "/jobs"
                        )
                        .permitAll()


                        .requestMatchers(
                                "/api/recruiter/**"
                        )
                        .hasRole("RECRUITER")


                        .requestMatchers(
                                "/api/candidate/**"
                        )
                        .hasRole("CANDIDATE")


                        .requestMatchers(
                                HttpMethod.POST,
                                "/companies"
                        )
                        .hasRole("ADMIN")


                        .requestMatchers(
                                HttpMethod.PUT,
                                "/companies/*/recruiters/*"
                        )
                        .hasRole("ADMIN")


                        .requestMatchers(
                                HttpMethod.POST,
                                "/jobs"
                        )
                        .hasRole("RECRUITER")


                        .requestMatchers(
                                HttpMethod.PUT,
                                "/jobs/**"
                        )
                        .hasRole("RECRUITER")


                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/jobs/**"
                        )
                        .hasRole("RECRUITER")


                        .requestMatchers(
                                HttpMethod.POST,
                                "/jobs/*/apply"
                        )
                        .hasRole("CANDIDATE")


                        .requestMatchers(
                                HttpMethod.GET,
                                "/jobs/*/applicants"
                        )
                        .hasRole("RECRUITER")


                        .requestMatchers(
                                "/admin/**"
                        )
                        .hasRole("ADMIN")


                        .requestMatchers(
                                HttpMethod.PUT,
                                "/applications/*/status"
                        )
                        .hasRole("RECRUITER")


                        .requestMatchers(
                                HttpMethod.GET,
                                "/applications/my"
                        )
                        .hasRole("CANDIDATE")


                        .requestMatchers(
                                HttpMethod.POST,
                                "/candidates/resume"
                        )
                        .hasRole("CANDIDATE")


                        .requestMatchers(
                                HttpMethod.POST,
                                "/questions"
                        )
                        .hasRole("RECRUITER")


                        .requestMatchers(
                                "/ai/**"
                        )
                        .permitAll()


                        .requestMatchers(
                                HttpMethod.POST,
                                "/interviews/*/generate-questions"
                        )
                        .hasRole("RECRUITER")


                        .requestMatchers(
                                HttpMethod.GET,
                                "/interviews/*/questions"
                        )
                        .hasRole("RECRUITER")


                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/interview/answer"
                        )
                        .hasRole("CANDIDATE")


                        .requestMatchers(
                                "/api/interview/evaluate/**"
                        )
                        .hasAnyRole(
                                "RECRUITER",
                                "CANDIDATE"
                        )

                        .requestMatchers(
                                "/",
                                "/swagger-ui/**",
                                "/v3/api-docs/**"
                        ).permitAll()


                        .anyRequest()
                        .authenticated()

                )

                .exceptionHandling(exception -> exception

                        .authenticationEntryPoint(
                                (request, response, authException) -> {
                                    response.setStatus(401);
                                }
                        )

                        .accessDeniedHandler(
                                (request, response, accessDeniedException) -> {
                                    response.setStatus(403);
                                }
                        )

                )

                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );


        return http.build();
    }
}