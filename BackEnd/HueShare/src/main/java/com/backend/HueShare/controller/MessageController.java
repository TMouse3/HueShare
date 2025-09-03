package com.backend.HueShare.controller;

import com.backend.HueShare.entity.Message;
import com.backend.HueShare.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = "*")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @GetMapping
    public ResponseEntity<List<Message>> getAllMessages() {
        List<Message> messages = messageService.getAllMessages();
        return ResponseEntity.ok(messages);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Message> getMessageById(@PathVariable Integer id) {
        Optional<Message> message = messageService.getMessageById(id);
        return message.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/topic/{topicID}")
    public ResponseEntity<List<Message>> getMessagesByTopic(@PathVariable Integer topicID) {
        List<Message> messages = messageService.getMessagesByTopic(topicID);
        return ResponseEntity.ok(messages);
    }

    @GetMapping("/user/{userID}")
    public ResponseEntity<List<Message>> getMessagesByUser(@PathVariable Integer userID) {
        List<Message> messages = messageService.getMessagesByUser(userID);
        return ResponseEntity.ok(messages);
    }

    @PostMapping
    public ResponseEntity<Message> createMessage(@RequestBody Message message) {
        Message savedMessage = messageService.saveMessage(message);
        return ResponseEntity.ok(savedMessage);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Message> updateMessage(@PathVariable Integer id, @RequestBody Message message) {
        Optional<Message> existingMessage = messageService.getMessageById(id);
        if (existingMessage.isPresent()) {
            message.setMessageID(id);
            Message updatedMessage = messageService.saveMessage(message);
            return ResponseEntity.ok(updatedMessage);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Integer id) {
        if (messageService.getMessageById(id).isPresent()) {
            messageService.deleteMessage(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
