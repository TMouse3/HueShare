package com.backend.HueShare.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TopicResponseDto {
    private Integer topicID;
    private String tittle;
    private String description;
    private Integer createBy;
    private Integer university;
    private LocalDateTime createAt;
}
