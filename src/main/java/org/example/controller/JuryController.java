package org.example.controller;

import org.example.dto.EvaluationDto;
import org.example.model.Evaluation;
import org.example.model.Project;
import org.example.service.EvaluationService;
import org.example.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/jury")
public class JuryController {

    private final EvaluationService evaluationService;
    private final ProjectService projectService;

    public JuryController(EvaluationService evaluationService, ProjectService projectService) {
        this.evaluationService = evaluationService;
        this.projectService = projectService;
    }

    @PostMapping("/evaluations")
    public ResponseEntity<Evaluation> evaluateProject(@RequestBody EvaluationDto dto, Principal principal) {
        return ResponseEntity.ok(evaluationService.evaluateProject(principal.getName(), dto));
    }

    @GetMapping("/projects")
    public ResponseEntity<List<Project>> getProjectsForEvaluation() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }
}