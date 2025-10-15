package org.example.devlap_sub.repository;

import org.example.devlap_sub.dto.TaskSummaryDto;
import org.example.devlap_sub.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * This query directly constructs TaskSummaryDto objects from the database.
     * The FQN (Fully Qualified Name) of the DTO is required.
     * @param assigneeId The ID of the user assigned to the tasks.
     * @return A list of task summaries.
     */
    @Query("SELECT new org.example.devlap_sub.dto.TaskSummaryDto(t.taskId, t.title, t.status, t.project.projectId, t.project.name) FROM Task t WHERE t.assignee.id = :assigneeId")
    List<TaskSummaryDto> findTaskSummariesByAssigneeId(@Param("assigneeId") Long assigneeId);
}
