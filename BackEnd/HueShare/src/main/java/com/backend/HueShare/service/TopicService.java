package com.backend.HueShare.service;

import com.backend.HueShare.entity.Topic;
import java.util.List;
import java.util.Optional;

public interface TopicService {
    List<Topic> getAllTopics();
    Optional<Topic> getTopicById(Integer id);
    List<Topic> getTopicsByUniversity(Integer uniID);
    List<Topic> getTopicsByUser(Integer userID);
    Topic saveTopic(Topic topic);
    void deleteTopic(Integer id);
}
