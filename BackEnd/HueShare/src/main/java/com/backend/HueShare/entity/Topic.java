package com.backend.HueShare.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Topic")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Topic {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TopicID")
    private Integer topicID;
    
    @Column(name = "Title", nullable = false, length = 255)
    private String title;
    
    @Column(name = "Description", columnDefinition = "nvarchar(max)")
    private String description;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CreateBy", nullable = false)
    private User createBy;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "University", nullable = false)
    private University university;
    
    @Column(name = "CreateAt")
    private LocalDateTime createAt;
    
    @OneToMany(mappedBy = "topic", cascade = CascadeType.ALL)
    private List<Message> messages;
    
    @OneToMany(mappedBy = "topic", cascade = CascadeType.ALL)
    private List<TopicMember> topicMembers;
    
    @PrePersist
    protected void onCreate() {
        createAt = LocalDateTime.now();
    }
}
