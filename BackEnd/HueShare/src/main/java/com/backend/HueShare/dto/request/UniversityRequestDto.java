package com.backend.HueShare.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UniversityRequestDto {
    
    @NotBlank(message = "UniName is required")
    @Size(max = 255, message = "UniName must not exceed 255 characters")
    private String uniName;
    
    @Size(max = 50, message = "UniShortName must not exceed 50 characters")
    private String uniShortName;
    
    private String description;
}
