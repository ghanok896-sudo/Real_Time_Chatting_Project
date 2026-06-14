package com.company.realtimechat.service;

import com.company.realtimechat.dto.UpdateUserRequest;
import com.company.realtimechat.dto.UserProfileResponse;

public interface UserService {

    UserProfileResponse getUserProfile(
            Long userId);

    UserProfileResponse updateUserProfile(
            Long userId,
            UpdateUserRequest request);

}