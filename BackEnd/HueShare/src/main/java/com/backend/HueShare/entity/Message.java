package com.backend.HueShare.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Message")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Message {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MessageID")
    private Integer messageID;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Topic", nullable = false)
    private Topic topic;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Sender", nullable = false)
    private User sender;
    
    @Column(name = "Content", columnDefinition = "nvarchar(max)")
    private String content;
    
    @Column(name = "MessageType", length = 20)
    private String messageType;
    
    @Column(name = "CreateAt")
    private LocalDateTime createAt;
    
    @OneToMany(mappedBy = "message", cascade = CascadeType.ALL)
    private List<File> files;
    
    @PrePersist
    protected void onCreate() {
        createAt = LocalDateTime.now();
    }
}
