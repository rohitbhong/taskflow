package com.example.taskflow.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.taskflow.entity.User;
import com.example.taskflow.enums.Role;
import com.example.taskflow.repository.UserRepository;

import lombok.RequiredArgsConstructor;


@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${admin.email}")
    private String adminEmail;

    @Value("${admin.password}")
    private String adminPassword;




    @Override
    public void run(String... args) throws Exception {
        if(!userRepository.existsByEmail(adminEmail)){

            User admin=new User();
            admin.setName("Admin");
            admin.setEmail(adminEmail);
            admin.setPassword(
                passwordEncoder.encode(adminPassword)
            );

            admin.setRole(Role.ADMIN);

            userRepository.save(admin);
        }
        
    }

}
