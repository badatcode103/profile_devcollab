package org.example.devlap_sub.repository;

import java.util.List;

import org.example.devlap_sub.dto.ProjectSummaryDto;
import org.example.devlap_sub.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    @Query("SELECT new org.example.devlap_sub.dto.ProjectSummaryDto(p.projectId, p.name, 'Owner') FROM Project p WHERE p.createdBy.id = :userId")
    List<ProjectSummaryDto> findProjectSummariesCreatedByUser(@Param("userId") Long userId);
}
