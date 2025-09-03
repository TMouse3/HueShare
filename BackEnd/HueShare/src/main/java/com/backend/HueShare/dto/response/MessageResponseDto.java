package com.backend.HueShare.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageResponseDto {
    private Integer messageID;
    private Integer topic;
    private Integer sender;
    private String content;
    private String messageType;
    private LocalDateTime createAt;
}
