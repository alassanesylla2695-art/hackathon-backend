package org.example.controller;

import org.example.dto.TeamDto;
import org.example.model.Team;
import org.example.service.TeamService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class TeamController {

    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @PreAuthorize("hasRole('PARTICIPANT')")
    @PostMapping
    public ResponseEntity<Team> createTeam(@RequestBody TeamDto dto, Principal principal) {
        return ResponseEntity.ok(teamService.createTeam(principal.getName(), dto));
    }
    @PreAuthorize("hasRole('PARTICIPANT')")
    @PostMapping("/{id}/join")
    public ResponseEntity<Void> joinTeam(@PathVariable("id") Long id, Principal principal) {
        teamService.joinTeam(principal.getName(), id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/members")
    public ResponseEntity<List<org.example.dto.TeamMemberDto>> getMembers(@PathVariable("id") Long id) {
        return ResponseEntity.ok(teamService.getMembers(id));
    }

    @GetMapping
    public ResponseEntity<List<Team>> getAllTeams() {
        return ResponseEntity.ok(teamService.getAllTeams());
    }
}