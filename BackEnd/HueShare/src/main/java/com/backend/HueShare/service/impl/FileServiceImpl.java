package com.backend.HueShare.service.impl;

import com.backend.HueShare.entity.File;
import com.backend.HueShare.repository.FileRepository;
import com.backend.HueShare.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FileServiceImpl implements FileService {

    @Autowired
    private FileRepository fileRepository;

    @Override
    public List<File> getAllFiles() {
        return fileRepository.findAll();
    }

    @Override
    public Optional<File> getFileById(Integer id) {
        return fileRepository.findById(id);
    }

    @Override
    public List<File> getFilesByMessage(Integer messageID) {
        return fileRepository.findByMessageMessageID(messageID);
    }

    @Override
    public List<File> getFilesByType(String fileType) {
        return fileRepository.findByFileType(fileType);
    }

    @Override
    public File saveFile(File file) {
        return fileRepository.save(file);
    }

    @Override
    public void deleteFile(Integer id) {
        fileRepository.deleteById(id);
    }
}
