package com.backend.HueShare.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TopicMemberId implements Serializable {
    
    @Column(name = "Topic")
    private Integer topic;
    
    @Column(name = "[User]")
    private Integer user;
}
