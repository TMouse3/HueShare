package com.backend.HueShare.controller;

import com.backend.HueShare.entity.Topic;
import com.backend.HueShare.service.TopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/topics")
@CrossOrigin(origins = "*")
public class TopicController {

    @Autowired
    private TopicService topicService;

    @GetMapping
    public ResponseEntity<List<Topic>> getAllTopics() {
        List<Topic> topics = topicService.getAllTopics();
        return ResponseEntity.ok(topics);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Topic> getTopicById(@PathVariable Integer id) {
        Optional<Topic> topic = topicService.getTopicById(id);
        return topic.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/university/{uniID}")
    public ResponseEntity<List<Topic>> getTopicsByUniversity(@PathVariable Integer uniID) {
        List<Topic> topics = topicService.getTopicsByUniversity(uniID);
        return ResponseEntity.ok(topics);
    }

    @GetMapping("/user/{userID}")
    public ResponseEntity<List<Topic>> getTopicsByUser(@PathVariable Integer userID) {
        List<Topic> topics = topicService.getTopicsByUser(userID);
        return ResponseEntity.ok(topics);
    }

    @PostMapping
    public ResponseEntity<Topic> createTopic(@RequestBody Topic topic) {
        Topic savedTopic = topicService.saveTopic(topic);
        return ResponseEntity.ok(savedTopic);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Topic> updateTopic(@PathVariable Integer id, @RequestBody Topic topic) {
        Optional<Topic> existingTopic = topicService.getTopicById(id);
        if (existingTopic.isPresent()) {
            topic.setTopicID(id);
            Topic updatedTopic = topicService.saveTopic(topic);
            return ResponseEntity.ok(updatedTopic);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTopic(@PathVariable Integer id) {
        if (topicService.getTopicById(id).isPresent()) {
            topicService.deleteTopic(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
