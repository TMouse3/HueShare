package com.backend.HueShare.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TopicMemberResponseDto {
    private Integer topic;
    private Integer user;
    private LocalDateTime joinedAt;
}


