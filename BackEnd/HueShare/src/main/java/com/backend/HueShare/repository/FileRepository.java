package com.backend.HueShare.repository;

import com.backend.HueShare.entity.File;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FileRepository extends JpaRepository<File, Integer> {
    List<File> findByMessageMessageID(Integer messageID);
    List<File> findByFileType(String fileType);
}
