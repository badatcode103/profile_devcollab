package org.example.devlap_sub.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor // This constructor is crucial for the JPA SELECT NEW query
public class ProjectSummaryDto {
    private Long projectId;
    private String projectName;
    private String userRoleInProject;
}
