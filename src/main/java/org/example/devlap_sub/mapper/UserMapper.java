package org.example.devlap_sub.mapper;

import java.util.List;

import org.example.devlap_sub.dto.ProjectSummaryDto;
import org.example.devlap_sub.dto.TaskSummaryDto;
import org.example.devlap_sub.dto.UserProfileDto;
import org.example.devlap_sub.entity.User;
import org.example.devlap_sub.repository.ProjectMemberRepository;
import org.example.devlap_sub.repository.TaskRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private ProjectMemberRepository projectMemberRepository;

    @Autowired
    private TaskRepository taskRepository;

    public UserProfileDto toUserProfileDto(User user) {
        UserProfileDto userProfileDto = modelMapper.map(user, UserProfileDto.class);

        // Use existing repository DTO projections
        List<ProjectSummaryDto> projectSummaries = projectMemberRepository.findProjectSummariesByUserId(user.getId());
        userProfileDto.setAssignedProjects(projectSummaries);

        List<TaskSummaryDto> taskSummaries = taskRepository.findTaskSummariesByAssigneeId(user.getId());
        userProfileDto.setAssignedTasks(taskSummaries);

        return userProfileDto;
    }
}
