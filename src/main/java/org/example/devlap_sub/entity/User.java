package org.example.devlap_sub.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "Userss") // Explicitly set table name to avoid reserved keyword 'user'
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long id;

    @Column(unique = true, nullable = false, length = 255)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 256)
    private byte[] passwordHash;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(name = "avatar_url", length = 512)
    private String avatarUrl;

    @Column(length = 1000)
    private String bio;

    @Column(length = 500)
    private String skills;

    @Column(length = 64)
    private String timezone;

    @Column(name = "preferred_language", length = 16)
    private String preferredLanguage;

    @Column(nullable = false, length = 16)
    private String status = "active";

    @Column(name = "last_seen")
    private LocalDateTime lastSeen;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
