package com.company.realtimechat.service.impl;


import org.springframework.stereotype.Service;

import com.company.realtimechat.dto.UpdateUserRequest;
import com.company.realtimechat.dto.UserProfileResponse;
import com.company.realtimechat.entity.User;
import com.company.realtimechat.exception.ResourceNotFoundException;
import com.company.realtimechat.repository.UserRepository;
import com.company.realtimechat.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl
        implements UserService {

    private final UserRepository userRepository;
    
    public UserServiceImpl(
            UserRepository userRepository) {

        this.userRepository = userRepository;
    }

    @Override
    public UserProfileResponse getUserProfile(
            Long userId) {

        User user =
                userRepository.findById(userId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "User not found"));

        return mapToResponse(user);
    }

    @Override
    public UserProfileResponse updateUserProfile(
            Long userId,
            UpdateUserRequest request) {

        User user =
                userRepository.findById(userId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "User not found"));

        user.setFullName(
                request.getFullName());

        userRepository.save(user);

        return mapToResponse(user);
    }

    private UserProfileResponse mapToResponse(
            User user) {

    	UserProfileResponse response = new UserProfileResponse();

    	response.setUserId(
    	        user.getUserId());

    	response.setFullName(
    	        user.getFullName());

    	response.setEmail(
    	        user.getEmail());

    	response.setRole(
    	        user.getRole().name());

    	response.setStatus(
    	        user.getStatus());

    	return response;
    }

}