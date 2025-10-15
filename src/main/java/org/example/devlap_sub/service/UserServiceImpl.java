package org.example.devlap_sub.service;

import java.util.List;

import org.example.devlap_sub.dto.ProjectSummaryDto;
import org.example.devlap_sub.dto.TaskSummaryDto;
import org.example.devlap_sub.dto.UserPatchDto;
import org.example.devlap_sub.dto.UserProfileDto;
import org.example.devlap_sub.entity.User;
import org.example.devlap_sub.repository.ProjectMemberRepository;
import org.example.devlap_sub.repository.ProjectRepository;
import org.example.devlap_sub.repository.TaskRepository;
import org.example.devlap_sub.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProjectMemberRepository projectMemberRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private ProjectRepository projectRepository;

    @Override
    @Transactional(readOnly = true)
    public UserProfileDto getUserProfileById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        // 1. Map basic user info
        UserProfileDto userProfileDto = modelMapper.map(user, UserProfileDto.class);

        // 2. Fetch project summaries: created-by and membership-based, then merge unique
        List<ProjectSummaryDto> createdProjects = projectRepository.findProjectSummariesCreatedByUser(userId);
        List<ProjectSummaryDto> membershipProjects = projectMemberRepository.findProjectSummariesByUserId(userId);
        List<ProjectSummaryDto> mergedProjects = new java.util.ArrayList<>(createdProjects);
        for (ProjectSummaryDto m : membershipProjects) {
            boolean exists = mergedProjects.stream().anyMatch(c -> c.getProjectId().equals(m.getProjectId()));
            if (!exists) {
                mergedProjects.add(m);
            }
        }
        userProfileDto.setAssignedProjects(mergedProjects);

        // 3. Fetch task summaries directly from the database using the correct method
        List<TaskSummaryDto> taskSummaries = taskRepository.findTaskSummariesByAssigneeId(userId);
        userProfileDto.setAssignedTasks(taskSummaries);

        return userProfileDto;
    }

    @Override
    @Transactional
    public UserProfileDto patchUserProfile(Long userId, UserPatchDto userPatchDto) {
        User userToUpdate = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        if (userPatchDto.getName() != null) userToUpdate.setName(userPatchDto.getName());
        if (userPatchDto.getEmail() != null) userToUpdate.setEmail(userPatchDto.getEmail());
        if (userPatchDto.getBio() != null) userToUpdate.setBio(userPatchDto.getBio());
        if (userPatchDto.getSkills() != null) userToUpdate.setSkills(userPatchDto.getSkills());
        if (userPatchDto.getAvatarUrl() != null) userToUpdate.setAvatarUrl(userPatchDto.getAvatarUrl());

        userRepository.save(userToUpdate);

        // After patching, call the main method to get the full, updated DTO
        return this.getUserProfileById(userId);
    }
}
