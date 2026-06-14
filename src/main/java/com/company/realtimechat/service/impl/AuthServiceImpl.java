package com.company.realtimechat.service.impl;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.company.realtimechat.dto.UserRegistrationRequest;
import com.company.realtimechat.dto.ApiResponse;
import com.company.realtimechat.dto.JwtAuthenticationResponse;
import com.company.realtimechat.dto.LoginRequest;
/*import com.company.realtimechat.dto.LoginResponse;*/
import com.company.realtimechat.entity.User;
import com.company.realtimechat.entity.UserRole;
import com.company.realtimechat.entity.UserStatus;
import com.company.realtimechat.exception.InvalidCredentialsException;
import com.company.realtimechat.exception.ResourceNotFoundException;
import com.company.realtimechat.exception.UserAlreadyExistsException;
import com.company.realtimechat.repository.UserRepository;
import com.company.realtimechat.security.JwtTokenProvider;
import com.company.realtimechat.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl
        implements AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;
    
    private final JwtTokenProvider jwtTokenProvider ;
    
    public AuthServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtTokenProvider jwtTokenProvider) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider=jwtTokenProvider;
    }


    @Override
    public ApiResponse registerUser(
            UserRegistrationRequest request) {

        if (userRepository.existsByEmail(
                request.getEmail())) {

            throw new UserAlreadyExistsException(
                    "User already exists with email : "
                            + request.getEmail());
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));
        user.setRole(UserRole.USER);
        
        user.setStatus(
                UserStatus.OFFLINE);

        userRepository.save(user);

        return new ApiResponse(
                "User registered successfully");
    }
    
    
    
	/*
	 * //Login
	 * 
	 * @Override public LoginResponse loginUser( LoginRequest request) {
	 * 
	 * User user = userRepository.findByEmail( request.getEmail()) .orElseThrow( ()
	 * -> new InvalidCredentialsException( "Invalid email or password"));
	 * 
	 * if (!passwordEncoder.matches( request.getPassword(), user.getPassword())) {
	 * 
	 * throw new InvalidCredentialsException( "Invalid email or password"); }
	 * 
	 * return new LoginResponse( user.getUserId(), user.getFullName(),
	 * user.getEmail(), "Login successful"); }
	 */
    
    
    @Override
    public JwtAuthenticationResponse loginUser(
            LoginRequest request) {

        User user =
                userRepository.findByEmail(
                        request.getEmail())
                        .orElseThrow(
                                () -> new InvalidCredentialsException(
                                        "Invalid email or password"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new InvalidCredentialsException(
                    "Invalid email or password");
        }

        user.setStatus(
                UserStatus.ONLINE);
        userRepository.save(user);
        
        String token =
                jwtTokenProvider.generateToken(
                        user.getEmail());

          JwtAuthenticationResponse response =
                new JwtAuthenticationResponse(token,"Bearer");

        return response;
    }
    
    //Logout
    public ApiResponse logoutUser(
            Long userId) {

        User user =
                userRepository.findById(userId)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "User not found"));

        user.setStatus(
                UserStatus.OFFLINE);

        userRepository.save(user);

        return new ApiResponse(
                "Logout successful");
    }
    
}