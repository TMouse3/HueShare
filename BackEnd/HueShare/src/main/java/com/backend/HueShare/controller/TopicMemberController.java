package com.backend.HueShare.controller;

import com.backend.HueShare.entity.TopicMember;
import com.backend.HueShare.entity.TopicMemberId;
import com.backend.HueShare.service.TopicMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/topic-members")
@CrossOrigin(origins = "*")
public class TopicMemberController {

    @Autowired
    private TopicMemberService topicMemberService;

    @GetMapping
    public ResponseEntity<List<TopicMember>> getAllTopicMembers() {
        List<TopicMember> topicMembers = topicMemberService.getAllTopicMembers();
        return ResponseEntity.ok(topicMembers);
    }

    @GetMapping("/topic/{topicID}")
    public ResponseEntity<List<TopicMember>> getTopicMembersByTopic(@PathVariable Integer topicID) {
        List<TopicMember> topicMembers = topicMemberService.getTopicMembersByTopic(topicID);
        return ResponseEntity.ok(topicMembers);
    }

    @GetMapping("/user/{userID}")
    public ResponseEntity<List<TopicMember>> getTopicMembersByUser(@PathVariable Integer userID) {
        List<TopicMember> topicMembers = topicMemberService.getTopicMembersByUser(userID);
        return ResponseEntity.ok(topicMembers);
    }
    
    @GetMapping("/check/{topicID}/{userID}")
    public ResponseEntity<Boolean> checkUserJoinedTopic(@PathVariable Integer topicID, @PathVariable Integer userID) {
        boolean joined = topicMemberService.checkUserJoinedTopic(topicID, userID);
        return ResponseEntity.ok(joined);
    }

    @PostMapping
    public ResponseEntity<TopicMember> createTopicMember(@RequestBody TopicMember topicMember) {
        try {
            TopicMember savedTopicMember = topicMemberService.saveTopicMember(topicMember);
            return ResponseEntity.ok(savedTopicMember);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(null);
        }
    }

    @DeleteMapping("/{topicID}/{userID}")
    public ResponseEntity<Void> deleteTopicMember(@PathVariable Integer topicID, @PathVariable Integer userID) {
        TopicMemberId id = new TopicMemberId(topicID, userID);
        if (topicMemberService.getTopicMemberById(id).isPresent()) {
            topicMemberService.deleteTopicMember(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
