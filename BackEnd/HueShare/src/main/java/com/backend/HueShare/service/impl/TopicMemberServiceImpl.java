package com.backend.HueShare.service.impl;

import com.backend.HueShare.entity.TopicMember;
import com.backend.HueShare.entity.TopicMemberId;
import com.backend.HueShare.repository.TopicMemberRepository;
import com.backend.HueShare.service.TopicMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
    public TopicMember saveTopicMember(TopicMember topicMember) {
        return topicMemberRepository.save(topicMember);
    }

    @Override
    public void deleteTopicMember(TopicMemberId id) {
        topicMemberRepository.deleteById(id);
    }
}
