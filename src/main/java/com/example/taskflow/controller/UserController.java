package com.example.taskflow.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.taskflow.dto.response.UserResponse;
import com.example.taskflow.entity.User;
import com.example.taskflow.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // getting the user profile
    @GetMapping("/profile")
    public ResponseEntity<UserResponse> getProfile(
            Authentication authentication) {

        String email = authentication.getName();

        UserResponse response = userService.getProfile(email);

        return ResponseEntity.ok(response);
    }

    // getting all the employee/users

    @GetMapping("/allusers")
    public ResponseEntity<List<UserResponse>> getAllUsers(){

       return ResponseEntity.ok(userService.getAllUsers());

        
    }
}