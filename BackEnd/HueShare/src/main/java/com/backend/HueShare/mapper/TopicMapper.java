package com.backend.HueShare.mapper;

import com.backend.HueShare.entity.Topic;
import com.backend.HueShare.dto.response.TopicResponseDto;

public class TopicMapper {
    public static TopicResponseDto toDto(Topic topic) {
        if (topic == null) return null;
        return new TopicResponseDto(
            topic.getTopicID(),
            topic.getTitle(),
            topic.getDescription(),
            topic.getCreateBy() != null ? topic.getCreateBy().getUserID() : null,
            topic.getUniversity() != null ? topic.getUniversity().getUniID() : null,
            topic.getCreateAt()
        );
    }
}
