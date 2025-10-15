package org.example.devlap_sub.repository;

import java.util.List;

import org.example.devlap_sub.dto.ProjectSummaryDto;
import org.example.devlap_sub.entity.ProjectMember;
import org.example.devlap_sub.entity.ProjectMemberId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember, ProjectMemberId> {

    /**
     * This query directly constructs ProjectSummaryDto objects from the database.
     * The FQN (Fully Qualified Name) of the DTO is required.
     * @param userId The ID of the user.
     * @return A list of project summaries.
     */
    @Query("SELECT DISTINCT new org.example.devlap_sub.dto.ProjectSummaryDto(pm.project.projectId, pm.project.name, pm.roleInProject) "
         + "FROM ProjectMember pm WHERE pm.id.userId = :userId")
    List<ProjectSummaryDto> findProjectSummariesByUserId(@Param("userId") Long userId);
}
