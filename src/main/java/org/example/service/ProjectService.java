package org.example.service;

import org.example.dto.ProjectDto;
import org.example.model.Project;
import org.example.model.Team;
import org.example.model.TeamMember;
import org.example.model.User;
import org.example.repository.ProjectRepository;
import org.example.repository.TeamMemberRepository;
import org.example.repository.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final TeamMemberRepository teamMemberRepository;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepository projectRepository, TeamMemberRepository teamMemberRepository, UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.teamMemberRepository = teamMemberRepository;
        this.userRepository = userRepository;
    }

    public Project submitProject(String username, ProjectDto dto) {
        Team team = getTeamOfUser(username);

        if (projectRepository.findByTeamId(team.getId()).isPresent()) {
            throw new IllegalStateException("Votre équipe a déjà soumis un projet. Utilisez PUT pour le modifier.");
        }

        Project project = new Project();
        project.setTitle(dto.getTitle());
        project.setDescription(dto.getDescription());
        project.setGithubLink(dto.getGithubLink());
        project.setTeam(team);

        return projectRepository.save(project);
    }

    public Project updateProject(String username, Long id, ProjectDto dto) {
        Team team = getTeamOfUser(username);
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Projet non trouvé"));

        if (!project.getTeam().getId().equals(team.getId())) {
            throw new IllegalStateException("Ce projet n'appartient pas à votre équipe");
        }

        project.setTitle(dto.getTitle());
        project.setDescription(dto.getDescription());
        project.setGithubLink(dto.getGithubLink());
        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    private Team getTeamOfUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable"));
        TeamMember member = teamMemberRepository.findByUserId(user.getId())
                .orElseThrow(() -> new IllegalStateException("Vous n'êtes dans aucune équipe"));
        return member.getTeam();
    }
}