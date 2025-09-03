package com.backend.HueShare.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {
    private Integer userID;
    private String userFullName;
    private String email;
    private String role;
    private LocalDateTime createAt;
    private String avatarPath;
}
