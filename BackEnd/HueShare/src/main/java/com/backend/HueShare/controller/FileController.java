package com.backend.HueShare.controller;

import com.backend.HueShare.entity.File;
import com.backend.HueShare.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/files")
@CrossOrigin(origins = "*")
public class FileController {

    @Autowired
    private FileService fileService;

    @GetMapping
    public ResponseEntity<List<File>> getAllFiles() {
        List<File> files = fileService.getAllFiles();
        return ResponseEntity.ok(files);
    }

    @GetMapping("/{id}")
    public ResponseEntity<File> getFileById(@PathVariable Integer id) {
        Optional<File> file = fileService.getFileById(id);
        return file.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/message/{messageID}")
    public ResponseEntity<List<File>> getFilesByMessage(@PathVariable Integer messageID) {
        List<File> files = fileService.getFilesByMessage(messageID);
        return ResponseEntity.ok(files);
    }

    @GetMapping("/type/{fileType}")
    public ResponseEntity<List<File>> getFilesByType(@PathVariable String fileType) {
        List<File> files = fileService.getFilesByType(fileType);
        return ResponseEntity.ok(files);
    }

    @PostMapping
    public ResponseEntity<File> createFile(@RequestBody File file) {
        File savedFile = fileService.saveFile(file);
        return ResponseEntity.ok(savedFile);
    }

    @PutMapping("/{id}")
    public ResponseEntity<File> updateFile(@PathVariable Integer id, @RequestBody File file) {
        Optional<File> existingFile = fileService.getFileById(id);
        if (existingFile.isPresent()) {
            file.setFileID(id);
            File updatedFile = fileService.saveFile(file);
            return ResponseEntity.ok(updatedFile);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFile(@PathVariable Integer id) {
        if (fileService.getFileById(id).isPresent()) {
            fileService.deleteFile(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
