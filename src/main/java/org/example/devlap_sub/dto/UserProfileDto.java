package org.example.devlap_sub.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class UserProfileDto {

    // --- Basic User Information ---
    private Long id;
    private String email;
    private String name;
    private String avatarUrl;
    private String bio;
    private String skills;
    private String timezone;
    private String preferredLanguage;
    private String status;
    private LocalDateTime lastSeen;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // --- Aggregated Information ---
    private List<ProjectSummaryDto> assignedProjects;
    private List<TaskSummaryDto> assignedTasks;
}
