package com.backend.HueShare.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TopicRequestDto {
    
    @NotBlank(message = "Tittle is required")
    @Size(max = 255, message = "Tittle must not exceed 255 characters")
    private String tittle;
    
    private String description;
    
    @NotNull(message = "CreateBy is required")
    private Integer createBy;
    
    @NotNull(message = "University is required")
    private Integer university;
}
