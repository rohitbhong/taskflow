package com.example.taskflow.dto.response;

import java.time.LocalDateTime;

import com.example.taskflow.enums.Role;

import lombok.Data;

@Data
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private Role role;
    private LocalDateTime createdAt;
}