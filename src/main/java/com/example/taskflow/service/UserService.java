package com.example.taskflow.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.taskflow.dto.response.UserResponse;
import com.example.taskflow.entity.User;
import com.example.taskflow.enums.Role;
import com.example.taskflow.exception.ResourceNotfoundException;
import com.example.taskflow.mapper.UserMapper;
import com.example.taskflow.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;


    // get the profile of user
    public UserResponse getProfile(String email){

       
        User user=userRepository.findByEmail(email).orElseThrow(()->new ResourceNotfoundException("user not found"));
        return userMapper.toResponse(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findByRole(Role.EMPLOYEE)
                            .stream()
                            .map(userMapper::toResponse)
                            .toList();
       
    }

    

}
