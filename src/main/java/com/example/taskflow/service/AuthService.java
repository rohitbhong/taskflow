package com.example.taskflow.service;

import org.springframework.stereotype.Service;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.taskflow.dto.request.LoginRequest;
import com.example.taskflow.dto.request.RegisterRequest;
import com.example.taskflow.dto.response.AuthResponse;
import com.example.taskflow.dto.response.UserResponse;
import com.example.taskflow.entity.User;
import com.example.taskflow.enums.Role;
import com.example.taskflow.exception.EmailAlreadyExistsException;
import com.example.taskflow.exception.ResourceNotfoundException;
import com.example.taskflow.mapper.UserMapper;
import com.example.taskflow.repository.UserRepository;
import com.example.taskflow.security.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final JwtService jwtService;

   
    // registration of the user

    public UserResponse register(RegisterRequest request) {

        final AuthenticationManager authenticationManager;
        final JwtService jwtService;
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already registered");
        }

        User user = userMapper.toEntity(request);

        user.setPassword(
            passwordEncoder.encode(request.getPassword())
        );

        user.setRole(Role.EMPLOYEE);

        User savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);
    }


    // login of the user 
    public AuthResponse login(LoginRequest request){

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
            )
        );

        User user=userRepository.findByEmail(request.getEmail())
                                .orElseThrow(()-> new ResourceNotfoundException("user not found"));

        String token=jwtService.generateToken(user.getEmail());
        AuthResponse response=new AuthResponse();
        response.setToken(token);
        response.setUser(userMapper.toResponse(user));
        return response;

        
    }
}