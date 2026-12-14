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
                                    .requestMatchers("/api/recruiter/**")
                                    .hasRole("RECRUITER")

                                    .requestMatchers("/api/candidate/**")
                                    .hasRole("CANDIDATE")


                            // Public APIs
                            .requestMatchers(
                                    "/auth/register",
                                    "/auth/login"
                            )
                            .permitAll()



                            // View jobs publicly
                            .requestMatchers(
                                    HttpMethod.GET,
                                    "/jobs"
                            )
                            .permitAll()



                            // Admin creates company
                            .requestMatchers(
                                    HttpMethod.POST,
                                    "/companies"
                            )
                            .hasRole("ADMIN")



                            // Admin assigns recruiter to company
                            .requestMatchers(
                                    HttpMethod.PUT,
                                    "/companies/*/recruiters/*"
                            )
                            .hasRole("ADMIN")



                            // Recruiter creates job
                            .requestMatchers(
                                    HttpMethod.POST,
                                    "/jobs"
                            )
                            .hasRole("RECRUITER")



                            // Recruiter updates job
                            .requestMatchers(
                                    HttpMethod.PUT,
                                    "/jobs/**"
                            )
                            .hasRole("RECRUITER")



                            // Recruiter deletes job
                            .requestMatchers(
                                    HttpMethod.DELETE,
                                    "/jobs/**"
                            )
                            .hasRole("RECRUITER")



                            // Candidate applies for job
                            .requestMatchers(
                                    HttpMethod.POST,
                                    "/jobs/*/apply"
                            )
                            .hasRole("CANDIDATE")



                            // Recruiter views applicants
                            .requestMatchers(
                                    HttpMethod.GET,
                                    "/jobs/*/applicants"
                            )
                            .hasRole("RECRUITER")



                            // Admin APIs
                            .requestMatchers(
                                    "/admin/**"
                            )
                            .hasRole("ADMIN")

                            // Recruiter updates application status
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

                            // Candidate uploads resume
                            .requestMatchers(
                                    HttpMethod.POST,
                                    "/candidates/resume"
                            )
                            .hasRole("CANDIDATE")

                            // Recruiter creates interview questions
                            .requestMatchers(
                                    HttpMethod.POST,
                                    "/questions"
                            )
                            .hasRole("RECRUITER")

                            // AI testing APIs
                            .requestMatchers(
                                    "/ai/**"
                            )
                            .permitAll()
                                    // Recruiter generates AI interview questions
                                    .requestMatchers(
                                            HttpMethod.POST,
                                            "/interviews/*/generate-questions"
                                    )
                                    .hasRole("RECRUITER")


// Recruiter views interview questions
                                    .requestMatchers(
                                            HttpMethod.GET,
                                            "/interviews/*/questions"
                                    )
                                    .hasRole("RECRUITER")

                                    // Candidate submits interview answer
                                    .requestMatchers(
                                            HttpMethod.POST,
                                            "/api/interview/answer"
                                    )
                                    .hasRole("CANDIDATE")

// Recruiter evaluates candidate answer
                                    .requestMatchers(
                                            HttpMethod.POST,
                                            "/api/interview/evaluate/**"
                                    )
                                    .hasRole("RECRUITER")
                            // Everything else needs login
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