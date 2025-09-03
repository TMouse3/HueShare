package com.backend.HueShare.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "[User]")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "UserID")
    private Integer userID;
    
    @Column(name = "UserFullName", nullable = false, length = 50)
    private String userFullName;
    
    @Column(name = "Email", nullable = false, length = 100, unique = true)
    private String email;
    
    @Column(name = "Password", nullable = false, length = 100)
    private String password;
    
    @Column(name = "Role", nullable = false, length = 20)
    private String role;
    
    @Column(name = "CreateAt")
    private LocalDateTime createAt;
    
    @Column(name = "AvatarPath", length = 500, nullable = true)
    private String avatarPath;
    
    // Relationships
    @OneToMany(mappedBy = "createBy", cascade = CascadeType.ALL)
    private List<Topic> createdTopics;
    
    @OneToMany(mappedBy = "sender", cascade = CascadeType.ALL)
    private List<Message> sentMessages;
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<TopicMember> topicMemberships;
    
    @PrePersist
    protected void onCreate() {
        createAt = LocalDateTime.now();
    }
}
