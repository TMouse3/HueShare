package com.backend.HueShare.service.impl;

import com.backend.HueShare.entity.Topic;
import com.backend.HueShare.repository.TopicRepository;
import com.backend.HueShare.service.TopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TopicServiceImpl implements TopicService {

    @Autowired
    private TopicRepository topicRepository;

    @Override
    public List<Topic> getAllTopics() {
        return topicRepository.findAll();
    }

    @Override
    public Optional<Topic> getTopicById(Integer id) {
        return topicRepository.findById(id);
    }

    @Override
    public List<Topic> getTopicsByUniversity(Integer uniID) {
        return topicRepository.findByUniversity_UniID(uniID);
    }

    @Override
    public List<Topic> getTopicsByUser(Integer userID) {
        return topicRepository.findByCreateBy_UserID(userID);
    }

    @Override
    public Topic saveTopic(Topic topic) {
        return topicRepository.save(topic);
    }

    @Override
    public void deleteTopic(Integer id) {
        topicRepository.deleteById(id);
    }
}
