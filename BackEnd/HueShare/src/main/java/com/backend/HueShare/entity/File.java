package com.backend.HueShare.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "File")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class File {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FileID")
    private Integer fileID;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Message", nullable = false)
    private Message message;
    
    @Column(name = "FileName", nullable = false, length = 255)
    private String fileName;
    
    @Column(name = "FilePath", nullable = false, length = 500)
    private String filePath;
    
    @Column(name = "FileType", length = 20)
    private String fileType;
    
    @Column(name = "UploadedAt")
    private LocalDateTime uploadedAt;
    
    @PrePersist
    protected void onCreate() {
        uploadedAt = LocalDateTime.now();
    }
}
