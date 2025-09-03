package com.backend.HueShare.service.impl;

import com.backend.HueShare.entity.University;
import com.backend.HueShare.repository.UniversityRepository;
import com.backend.HueShare.service.UniversityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UniversityServiceImpl implements UniversityService {

    @Autowired
    private UniversityRepository universityRepository;

    @Override
    public List<University> getAllUniversities() {
        return universityRepository.findAll();
    }

    @Override
    public Optional<University> getUniversityById(Integer id) {
        return universityRepository.findById(id);
    }

    @Override
    public Optional<University> getUniversityByName(String uniName) {
        return universityRepository.findByUniName(uniName);
    }

    @Override
    public University saveUniversity(University university) {
        return universityRepository.save(university);
    }

    @Override
    public void deleteUniversity(Integer id) {
        universityRepository.deleteById(id);
    }
}
