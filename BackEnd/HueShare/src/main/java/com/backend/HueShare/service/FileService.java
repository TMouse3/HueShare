package com.backend.HueShare.service;

import com.backend.HueShare.entity.File;
import java.util.List;
import java.util.Optional;

public interface FileService {
    List<File> getAllFiles();
    Optional<File> getFileById(Integer id);
    List<File> getFilesByMessage(Integer messageID);
    List<File> getFilesByType(String fileType);
    File saveFile(File file);
    void deleteFile(Integer id);
}
