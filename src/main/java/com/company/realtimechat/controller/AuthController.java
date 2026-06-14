package com.company.realtimechat.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.company.realtimechat.dto.UserRegistrationRequest;
import com.company.realtimechat.dto.ApiResponse;
import com.company.realtimechat.dto.JwtAuthenticationResponse;
import com.company.realtimechat.dto.LoginRequest;
/*import com.company.realtimechat.dto.LoginResponse;*/
import com.company.realtimechat.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Validated
public class AuthController {

    private final AuthService authService;
    
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerUser(
            @Valid
            @RequestBody
            UserRegistrationRequest request) {

        ApiResponse response =
                authService.registerUser(
                        request);

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED);
    }
    
    
	/*
	 * @PostMapping("/login") public ResponseEntity<LoginResponse> loginUser(
	 * 
	 * @Valid
	 * 
	 * @RequestBody LoginRequest request) {
	 * 
	 * return ResponseEntity.ok( authService.loginUser(request)); }
	 */
    
    
    @PostMapping("/login")
    public ResponseEntity<JwtAuthenticationResponse> loginUser(
            @Valid
            @RequestBody LoginRequest request) {

        JwtAuthenticationResponse response =
                authService.loginUser(
                        request);

        return ResponseEntity.ok(
                response);
    }
    
    @PostMapping("/logout/{userId}")
    public ResponseEntity<ApiResponse>
            logoutUser(
                    @PathVariable Long userId) {

        return ResponseEntity.ok(
                authService.logoutUser(userId));
    }
}
