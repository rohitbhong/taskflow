package com.example.taskflow.mapper;

import org.springframework.stereotype.Component;

import com.example.taskflow.dto.request.RegisterRequest;
import com.example.taskflow.dto.response.UserResponse;
import com.example.taskflow.entity.User;

@Component
public class UserMapper {

    public User toEntity(RegisterRequest request) {

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        return user;
    }

    public UserResponse toResponse(User user) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setCreatedAt(user.getCreatedAt());

        return response;
    }
}