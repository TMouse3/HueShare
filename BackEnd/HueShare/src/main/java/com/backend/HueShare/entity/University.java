package com.backend.HueShare.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "University")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class University {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "UniID")
    private Integer uniID;
    
    @Column(name = "UniName", nullable = false, length = 255)
    private String uniName;
    
    @Column(name = "UniShortName", length = 50)
    private String uniShortName;
    
    @Column(name = "Description", columnDefinition = "nvarchar(max)")
    private String description;
    
    @Column(name = "CreateAt")
    private LocalDateTime createAt;
    
    @OneToMany(mappedBy = "university", cascade = CascadeType.ALL)
    private List<Topic> topics;
    
    @PrePersist
    protected void onCreate() {
        createAt = LocalDateTime.now();
    }
}
