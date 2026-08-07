package org.example.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "evaluations")
@Data
public class Evaluation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double score;
    private String comment;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    @ManyToOne @JoinColumn(name = "jury_id")
    private User jury;
}