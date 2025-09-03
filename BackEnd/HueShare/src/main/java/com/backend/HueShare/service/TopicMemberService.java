package com.backend.HueShare.service;

import com.backend.HueShare.entity.TopicMember;
import com.backend.HueShare.entity.TopicMemberId;
import java.util.List;
import java.util.Optional;

public interface TopicMemberService {
    List<TopicMember> getAllTopicMembers();
    Optional<TopicMember> getTopicMemberById(TopicMemberId id);
    List<TopicMember> getTopicMembersByTopic(Integer topicID);
    List<TopicMember> getTopicMembersByUser(Integer userID);
    boolean checkUserJoinedTopic(Integer topicID, Integer userID);
    TopicMember saveTopicMember(TopicMember topicMember);
    void deleteTopicMember(TopicMemberId id);
}
