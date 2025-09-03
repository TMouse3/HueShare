package com.backend.HueShare.service;

import com.backend.HueShare.dto.request.UserRequestDto;
import com.backend.HueShare.dto.response.UserResponseDto;

public interface AuthService {
    UserResponseDto register(UserRequestDto userRequestDto);
    UserResponseDto login(UserRequestDto userRequestDto);
}
