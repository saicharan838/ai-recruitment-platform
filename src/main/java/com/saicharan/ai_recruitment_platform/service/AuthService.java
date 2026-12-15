package com.saicharan.ai_recruitment_platform.service;
import javax.sql.DataSource;
import com.saicharan.ai_recruitment_platform.dto.LoginRequest;
import com.saicharan.ai_recruitment_platform.entity.User;
import com.saicharan.ai_recruitment_platform.repository.UserRepository;
import com.saicharan.ai_recruitment_platform.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final DataSource dataSource;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            DataSource dataSource
    ) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.dataSource = dataSource;

    }
    public String login(LoginRequest request) {

        System.out.println("LOGIN EMAIL = " + request.getEmail());
        System.out.println("LOGIN PASSWORD = " + request.getPassword());

        userRepository.findAll().forEach(user -> {
            System.out.println("DB USER = " + user.getEmail());
        });

        try {
            System.out.println(
                    "DATABASE = " + dataSource.getConnection().getCatalog()
            );

            System.out.println(
                    "URL = " + dataSource.getConnection().getMetaData().getURL()
            );

        } catch(Exception e){
            e.printStackTrace();
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );


        if(!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )) {

            throw new RuntimeException("Invalid password");

        }


        return jwtService.generateToken(user);

    }


}