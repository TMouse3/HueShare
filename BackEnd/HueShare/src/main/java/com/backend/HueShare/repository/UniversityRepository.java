package com.backend.HueShare.repository;

import com.backend.HueShare.entity.University;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UniversityRepository extends JpaRepository<University, Integer> {
    Optional<University> findByUniName(String uniName);
    Optional<University> findByUniShortName(String uniShortName);
}
