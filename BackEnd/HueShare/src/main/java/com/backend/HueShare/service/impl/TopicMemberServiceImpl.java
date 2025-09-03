package com.backend.HueShare.service.impl;

import com.backend.HueShare.entity.TopicMember;
import com.backend.HueShare.entity.TopicMemberId;
import com.backend.HueShare.repository.TopicMemberRepository;
import com.backend.HueShare.service.TopicMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TopicMemberServiceImpl implements TopicMemberService {

    @Autowired
    private TopicMemberRepository topicMemberRepository;

    @Override
    public List<TopicMember> getAllTopicMembers() {
        return topicMemberRepository.findAll();
    }

    @Override
    public Optional<TopicMember> getTopicMemberById(TopicMemberId id) {
        return topicMemberRepository.findById(id);
    }

    @Override
    public List<TopicMember> getTopicMembersByTopic(Integer topicID) {
        return topicMemberRepository.findByIdTopic(topicID);
    }

    @Override
    public List<TopicMember> getTopicMembersByUser(Integer userID) {
        return topicMemberRepository.findByIdUser(userID);
    }
    
    @Override
    public boolean checkUserJoinedTopic(Integer topicID, Integer userID) {
        TopicMemberId id = new TopicMemberId(topicID, userID);
        return topicMemberRepository.findById(id).isPresent();
    }

    @Override
    public TopicMember saveTopicMember(TopicMember topicMember) {
        try {
            // Kiểm tra xem đã tham gia chưa
            TopicMemberId existingId = new TopicMemberId();
            existingId.setTopic(topicMember.getId().getTopic());
            existingId.setUser(topicMember.getId().getUser());
            
            if (topicMemberRepository.findById(existingId).isPresent()) {
                throw new RuntimeException("Bạn đã tham gia chủ đề này rồi!");
            }
            
            // Tạo entity mới để tránh vòng lặp
            TopicMember newTopicMember = new TopicMember();
            newTopicMember.setId(existingId);
            newTopicMember.setJoinedAt(LocalDateTime.now());
            
            return topicMemberRepository.save(newTopicMember);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public void deleteTopicMember(TopicMemberId id) {
        topicMemberRepository.deleteById(id);
    }
}
