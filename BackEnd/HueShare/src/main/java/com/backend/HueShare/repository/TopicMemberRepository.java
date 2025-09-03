package com.backend.HueShare.repository;

import com.backend.HueShare.entity.TopicMember;
import com.backend.HueShare.entity.TopicMemberId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TopicMemberRepository extends JpaRepository<TopicMember, TopicMemberId> {
    List<TopicMember> findByIdTopic(Integer topicID);
    List<TopicMember> findByIdUser(Integer userID);
}
