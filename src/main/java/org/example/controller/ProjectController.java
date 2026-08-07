package org.example.controller;

import org.example.dto.ProjectDto;
import org.example.model.Project;
import org.example.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PreAuthorize("hasRole('PARTICIPANT')")
    @PostMapping
    public ResponseEntity<Project> submitProject(@RequestBody ProjectDto dto, Principal principal) {
        return ResponseEntity.ok(projectService.submitProject(principal.getName(), dto));
    }

    @PreAuthorize("hasRole('PARTICIPANT')")
    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable("id") Long id, @RequestBody ProjectDto dto, Principal principal) {
        return ResponseEntity.ok(projectService.updateProject(principal.getName(), id, dto));
    }

    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }
}