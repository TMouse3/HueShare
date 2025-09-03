package com.backend.HueShare.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import jakarta.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TopicMemberRequestDto {
    
    @NotNull(message = "Topic is required")
    private Integer topic;
    
    @NotNull(message = "User is required")
    private Integer user;
}


