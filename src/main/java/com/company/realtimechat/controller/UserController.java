package com.company.realtimechat.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.company.realtimechat.dto.UpdateUserRequest;
import com.company.realtimechat.dto.UserProfileResponse;
import com.company.realtimechat.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    
    public UserController(
    		UserService userService) {

        this.userService=userService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserProfileResponse>
            getUserProfile(
                    @PathVariable Long userId) {

        return ResponseEntity.ok(
                userService.getUserProfile(userId));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserProfileResponse>
            updateUserProfile(
                    @PathVariable Long userId,
                    @Valid
                    @RequestBody UpdateUserRequest request) {

        return ResponseEntity.ok(
                userService.updateUserProfile(
                        userId,
                        request));
    }

}