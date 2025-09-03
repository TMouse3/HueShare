package com.backend.HueShare.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UniversityResponseDto {
    private Integer uniID;
    private String uniName;
    private String uniShortName;
    private String description;
    private LocalDateTime createAt;
}
