package org.example.service;

import org.example.dto.EvaluationDto;
import org.example.model.Evaluation;
import org.example.model.Project;
import org.example.model.User;
import org.example.repository.EvaluationRepository;
import org.example.repository.ProjectRepository;
import org.example.repository.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public EvaluationService(EvaluationRepository evaluationRepository, ProjectRepository projectRepository, UserRepository userRepository) {
        this.evaluationRepository = evaluationRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    public Evaluation evaluateProject(String juryUsername, EvaluationDto dto) {
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new IllegalArgumentException("Projet non trouvé"));
        User jury = userRepository.findByUsername(juryUsername)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable"));

        Evaluation evaluation = new Evaluation();
        evaluation.setScore(dto.getScore());
        evaluation.setComment(dto.getComment());
        evaluation.setProject(project);
        evaluation.setJury(jury);

        return evaluationRepository.save(evaluation);
    }

    public List<Evaluation> getAllEvaluations() {
        return evaluationRepository.findAll();
    }
}