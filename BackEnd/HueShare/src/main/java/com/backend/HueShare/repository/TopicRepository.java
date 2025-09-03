package com.backend.HueShare.repository;

import com.backend.HueShare.entity.Topic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TopicRepository extends JpaRepository<Topic, Integer> {
    List<Topic> findByUniversity_UniID(Integer uniID);
    List<Topic> findByCreateBy_UserID(Integer userID);
}
