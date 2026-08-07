package org.example.service;

import org.example.dto.TeamDto;
import org.example.model.Team;
import org.example.model.TeamMember;
import org.example.model.User;
import org.example.repository.TeamMemberRepository;
import org.example.repository.TeamRepository;
import org.example.repository.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {

    private final TeamRepository teamRepository;
    private final TeamMemberRepository teamMemberRepository;
    private final UserRepository userRepository;

    public TeamService(TeamRepository teamRepository, TeamMemberRepository teamMemberRepository, UserRepository userRepository) {
        this.teamRepository = teamRepository;
        this.teamMemberRepository = teamMemberRepository;
        this.userRepository = userRepository;
    }


    public Team createTeam(String username, TeamDto dto) {
        User user = getUser(username);
        teamMemberRepository.findByUserId(user.getId()).ifPresent(tm -> {
            throw new IllegalStateException("Vous êtes déjà membre d'une équipe");
        });
        Team team = new Team();
        team.setName(dto.getName());
        team.setCreatedBy(user);
        Team savedTeam = teamRepository.save(team);
        joinTeam(username, savedTeam.getId());
        return savedTeam;
    }


    public void joinTeam(String username, Long teamId) {
        User user = getUser(username);
        teamMemberRepository.findByUserId(user.getId()).ifPresent(tm -> {
            throw new IllegalStateException("Vous êtes déjà membre d'une équipe");
        });
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new IllegalArgumentException("Équipe non trouvée"));
        TeamMember member = new TeamMember();
        member.setTeam(team);
        member.setUser(user);
        teamMemberRepository.save(member);
    }
    public List<org.example.dto.TeamMemberDto> getMembers(Long teamId) {
        return teamMemberRepository.findByTeamId(teamId).stream()
                .map(tm -> new org.example.dto.TeamMemberDto(
                        tm.getUser().getId(),
                        tm.getUser().getUsername(),
                        tm.getUser().getRole().name()
                ))
                .toList();
    }


    private User getUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable"));
    }

    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }
}