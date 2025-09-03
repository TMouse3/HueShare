package com.backend.HueShare.service;

import com.backend.HueShare.entity.University;
import java.util.List;
import java.util.Optional;

public interface UniversityService {
    List<University> getAllUniversities();
    Optional<University> getUniversityById(Integer id);
    Optional<University> getUniversityByName(String uniName);
    University saveUniversity(University university);
    void deleteUniversity(Integer id);
}
