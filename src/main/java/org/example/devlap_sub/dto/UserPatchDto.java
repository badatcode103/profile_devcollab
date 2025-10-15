package org.example.devlap_sub.dto;

import lombok.Data;

/**
 * DTO for partially updating a user profile. Only non-null fields will be updated.
 */
@Data
public class UserPatchDto {
    private String name;
    private String email;
    private String bio;
    private String skills;
    private String avatarUrl;
}
