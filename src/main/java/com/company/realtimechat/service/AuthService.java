package com.company.realtimechat.service;


import com.company.realtimechat.dto.UserRegistrationRequest;
import com.company.realtimechat.dto.ApiResponse;
import com.company.realtimechat.dto.JwtAuthenticationResponse;
import com.company.realtimechat.dto.LoginRequest;
/*import com.company.realtimechat.dto.LoginResponse;*/

public interface AuthService {

    ApiResponse registerUser(
            UserRegistrationRequest request);
    
	/*
	 * LoginResponse loginUser( LoginRequest request);
	 */
    
    JwtAuthenticationResponse loginUser(
            LoginRequest request);
    
    ApiResponse logoutUser(
            Long userId);
}