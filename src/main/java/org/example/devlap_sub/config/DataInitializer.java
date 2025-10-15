package org.example.devlap_sub.config;

import java.nio.charset.StandardCharsets;

import org.example.devlap_sub.entity.Project;
import org.example.devlap_sub.entity.ProjectMember;
import org.example.devlap_sub.entity.ProjectMemberId;
import org.example.devlap_sub.entity.User;
import org.example.devlap_sub.repository.ProjectMemberRepository;
import org.example.devlap_sub.repository.ProjectRepository;
import org.example.devlap_sub.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserRepository userRepository,
                                      ProjectRepository projectRepository,
                                      ProjectMemberRepository projectMemberRepository) {
        return args -> {
            // Ensure at least one user exists
            User user = userRepository.findAll().stream().findFirst().orElseGet(() -> {
                User u = new User();
                u.setEmail("demo@example.com");
                u.setPasswordHash("demo-password".getBytes(StandardCharsets.UTF_8));
                u.setName("Demo User");
                u.setAvatarUrl(null);
                u.setBio("Demo account");
                u.setSkills("Java, Spring");
                return userRepository.save(u);
            });

            // Ensure at least one project exists
            Project project = projectRepository.findAll().stream().findFirst().orElseGet(() -> {
                Project p = new Project();
                p.setName("Demo Project");
                p.setDescription("Sample project for demo user");
                p.setCreatedBy(user);
                return projectRepository.save(p);
            });

            // Ensure membership exists linking the user to the project
            boolean hasMembership = projectMemberRepository
                    .existsById(createMembershipId(project.getProjectId(), user.getId()));
            if (!hasMembership) {
                ProjectMember member = new ProjectMember();
                member.setId(createMembershipId(project.getProjectId(), user.getId()));
                member.setProject(project);
                member.setUser(user);
                member.setRoleInProject("Owner");
                projectMemberRepository.save(member);
            }
        };
    }

    private ProjectMemberId createMembershipId(Long projectId, Long userId) {
        ProjectMemberId id = new ProjectMemberId();
        id.setProjectId(projectId);
        id.setUserId(userId);
        return id;
    }
}


