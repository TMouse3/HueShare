package com.backend.HueShare.service;

import com.backend.HueShare.entity.Message;
import java.util.List;
import java.util.Optional;

public interface MessageService {
    List<Message> getAllMessages();
    Optional<Message> getMessageById(Integer id);
    List<Message> getMessagesByTopic(Integer topicID);
    List<Message> getMessagesByUser(Integer userID);
    Message saveMessage(Message message);
    void deleteMessage(Integer id);
}
