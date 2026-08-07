package org.example.service;

import org.example.dto.LeaderboardEntry;
import org.example.model.Evaluation;
import org.example.model.Project;
import org.example.repository.EvaluationRepository;
import org.example.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaderboardService {

    private final ProjectRepository projectRepository;
    private final EvaluationRepository evaluationRepository;

    public LeaderboardService(ProjectRepository projectRepository, EvaluationRepository evaluationRepository) {
        this.projectRepository = projectRepository;
        this.evaluationRepository = evaluationRepository;
    }

    public List<LeaderboardEntry> computeLeaderboard() {
        List<Project> projects = projectRepository.findAll();

        List<LeaderboardEntry> entries = projects.stream()
                .map(p -> {
                    List<Evaluation> evals = evaluationRepository.findByProjectId(p.getId());
                    double avg = evals.stream()
                            .mapToDouble(Evaluation::getScore)
                            .average()
                            .orElse(0.0);
                    return new LeaderboardEntry(p.getTeam().getId(), p.getTeam().getName(), p.getTitle(), avg);
                })
                .sorted(Comparator.comparingDouble(LeaderboardEntry::getAverageScore).reversed())
                .collect(Collectors.toList());

        for (int i = 0; i < entries.size(); i++) {
            entries.get(i).setRank(i + 1);
        }
        return entries;
    }
}