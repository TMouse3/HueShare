package com.backend.HueShare.service.impl;

import com.backend.HueShare.entity.Message;
import com.backend.HueShare.repository.MessageRepository;
import com.backend.HueShare.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MessageServiceImpl implements MessageService {

    @Autowired
    private MessageRepository messageRepository;

    @Override
    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }

    @Override
    public Optional<Message> getMessageById(Integer id) {
        return messageRepository.findById(id);
    }

    @Override
    public List<Message> getMessagesByTopic(Integer topicID) {
        return messageRepository.findByTopicTopicID(topicID);
    }

    @Override
    public List<Message> getMessagesByUser(Integer userID) {
        return messageRepository.findBySenderUserID(userID);
    }

    @Override
    public Message saveMessage(Message message) {
        return messageRepository.save(message);
    }

    @Override
    public void deleteMessage(Integer id) {
        messageRepository.deleteById(id);
    }
}
