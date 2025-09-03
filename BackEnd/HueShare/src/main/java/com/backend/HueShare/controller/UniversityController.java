package com.backend.HueShare.controller;

import com.backend.HueShare.dto.response.UniversityResponseDto;
import com.backend.HueShare.entity.University;
import com.backend.HueShare.mapper.UniversityMapper;
import com.backend.HueShare.service.UniversityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/universities")
@CrossOrigin(origins = "*")
public class UniversityController {

    @Autowired
    private UniversityService universityService;

    @Autowired
    private UniversityMapper universityMapper; // Đảm bảo UniversityMapper là bean

    @GetMapping
    public ResponseEntity<List<UniversityResponseDto>> getAllUniversities() {
        List<UniversityResponseDto> universities = universityService.getAllUniversities().stream()
            .map(UniversityMapper::toDto)
            .collect(Collectors.toList());
        return ResponseEntity.ok(universities);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UniversityResponseDto> getUniversityById(@PathVariable Integer id) {
        Optional<University> university = universityService.getUniversityById(id);
        return university.map(u -> ResponseEntity.ok(universityMapper.toDto(u)))
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<University> createUniversity(@RequestBody University university) {
        University savedUniversity = universityService.saveUniversity(university);
        return ResponseEntity.ok(savedUniversity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<University> updateUniversity(@PathVariable Integer id, @RequestBody University university) {
        Optional<University> existingUniversity = universityService.getUniversityById(id);
        if (existingUniversity.isPresent()) {
            university.setUniID(id);
            University updatedUniversity = universityService.saveUniversity(university);
            return ResponseEntity.ok(updatedUniversity);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUniversity(@PathVariable Integer id) {
        if (universityService.getUniversityById(id).isPresent()) {
            universityService.deleteUniversity(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
