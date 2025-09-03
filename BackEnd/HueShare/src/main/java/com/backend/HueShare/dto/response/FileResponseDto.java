package com.backend.HueShare.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileResponseDto {
    private Integer fileID;
    private Integer message;
    private String fileName;
    private String filePath;
    private String fileType;
    private LocalDateTime uploadedAt;
}


