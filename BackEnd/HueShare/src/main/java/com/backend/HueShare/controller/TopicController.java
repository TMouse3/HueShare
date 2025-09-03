package com.backend.HueShare.controller;

import com.backend.HueShare.dto.response.TopicResponseDto;
import com.backend.HueShare.entity.Topic;
import com.backend.HueShare.mapper.TopicMapper;
import com.backend.HueShare.service.TopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/topics")
@CrossOrigin(origins = "*")
public class TopicController {

    @Autowired
    private TopicService topicService;

    @GetMapping
    public ResponseEntity<List<TopicResponseDto>> getAllTopics() {
        List<TopicResponseDto> topics = topicService.getAllTopics().stream()
            .map(TopicMapper::toDto)
            .collect(Collectors.toList());
        return ResponseEntity.ok(topics);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicResponseDto> getTopicById(@PathVariable Integer id) {
        Optional<Topic> topic = topicService.getTopicById(id);
        return topic.map(t -> ResponseEntity.ok(TopicMapper.toDto(t)))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/university/{uniID}")
    public ResponseEntity<List<TopicResponseDto>> getTopicsByUniversity(@PathVariable Integer uniID) {
        List<TopicResponseDto> topics = topicService.getTopicsByUniversity(uniID).stream()
            .map(TopicMapper::toDto)
            .collect(Collectors.toList());
        return ResponseEntity.ok(topics);
    }

    @GetMapping("/user/{userID}")
    public ResponseEntity<List<TopicResponseDto>> getTopicsByUser(@PathVariable Integer userID) {
        List<TopicResponseDto> topics = topicService.getTopicsByUser(userID).stream()
            .map(TopicMapper::toDto)
            .collect(Collectors.toList());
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
