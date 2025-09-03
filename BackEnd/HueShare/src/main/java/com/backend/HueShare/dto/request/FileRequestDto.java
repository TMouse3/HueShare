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
public class FileRequestDto {
    
    @NotNull(message = "Message is required")
    private Integer message;
    
    @NotBlank(message = "FileName is required")
    @Size(max = 255, message = "FileName must not exceed 255 characters")
    private String fileName;
    
    @NotBlank(message = "FilePath is required")
    @Size(max = 500, message = "FilePath must not exceed 500 characters")
    private String filePath;
    
    @Size(max = 20, message = "FileType must not exceed 20 characters")
    private String fileType;
}
