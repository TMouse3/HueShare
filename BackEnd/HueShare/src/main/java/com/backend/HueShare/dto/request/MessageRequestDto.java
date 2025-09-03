package com.backend.HueShare.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageRequestDto {
    
    @NotNull(message = "Topic is required")
    private Integer topic;
    
    @NotNull(message = "Sender is required")
    private Integer sender;
    
    private String content;
    
    @Size(max = 20, message = "MessageType must not exceed 20 characters")
    private String messageType;
}
