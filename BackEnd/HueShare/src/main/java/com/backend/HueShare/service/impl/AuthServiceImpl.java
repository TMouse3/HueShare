package com.backend.HueShare.service.impl;

import com.backend.HueShare.dto.request.UserRequestDto;
import com.backend.HueShare.dto.response.UserResponseDto;
import com.backend.HueShare.entity.User;
import com.backend.HueShare.service.AuthService;
import com.backend.HueShare.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDto register(UserRequestDto userRequestDto) {
        // Check if email already exists
        if (userService.existsByEmail(userRequestDto.getEmail())) {
            throw new RuntimeException("Email đã tồn tại");
        }

        // Create new user
        User user = new User();
        user.setUserFullName(userRequestDto.getUserFullName());
        user.setEmail(userRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        user.setRole("USER");

        User savedUser = userService.save(user);
        return convertToResponseDto(savedUser);
    }

    @Override
    public UserResponseDto login(UserRequestDto userRequestDto) {
        // Chuẩn hoá email đầu vào (trim + giữ đúng định dạng DB đang lưu)
        String emailInput = userRequestDto.getEmail() == null ? null : userRequestDto.getEmail().trim();
        String rawPassword = userRequestDto.getPassword() == null ? "" : userRequestDto.getPassword();

        User user = userService.findByEmail(emailInput);
        if (user == null) {
            throw new RuntimeException("Email hoặc mật khẩu không đúng");
        }

        String storedPassword = user.getPassword();

        boolean isBcrypt = storedPassword != null && (storedPassword.startsWith("$2a$") || storedPassword.startsWith("$2b$") || storedPassword.startsWith("$2y$"));

        boolean passwordOk = isBcrypt
                ? passwordEncoder.matches(rawPassword, storedPassword)
                : rawPassword.equals(storedPassword);

        if (!passwordOk) {
            throw new RuntimeException("Email hoặc mật khẩu không đúng");
        }

        return convertToResponseDto(user);
    }

    private UserResponseDto convertToResponseDto(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setUserID(user.getUserID());
        dto.setUserFullName(user.getUserFullName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setCreateAt(user.getCreateAt());
        dto.setAvatarPath(user.getAvatarPath() != null ? user.getAvatarPath() : "");
        return dto;
    }
}
