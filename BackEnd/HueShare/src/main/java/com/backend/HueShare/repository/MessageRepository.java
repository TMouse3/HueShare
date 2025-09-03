package com.backend.HueShare.repository;

import com.backend.HueShare.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Integer> {
    List<Message> findByTopicTopicID(Integer topicID);
    List<Message> findBySenderUserID(Integer userID);
}
