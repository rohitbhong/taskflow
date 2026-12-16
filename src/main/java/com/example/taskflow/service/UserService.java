package com.example.taskflow.service;

import org.springframework.stereotype.Service;

import com.example.taskflow.dto.response.UserResponse;
import com.example.taskflow.entity.User;
import com.example.taskflow.exception.ResourceNotfoundException;
import com.example.taskflow.mapper.UserMapper;
import com.example.taskflow.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponse getProfile(String email){

       
        User user=userRepository.findByEmail(email).orElseThrow(()->new ResourceNotfoundException("user not found"));
        return userMapper.toResponse(user);
    }

    

}
