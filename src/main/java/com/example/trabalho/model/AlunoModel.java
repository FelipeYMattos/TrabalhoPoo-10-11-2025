package com.example.trabalho.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table (name = "alunos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AlunoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String matricula;

    private StatusAluno status;

    @ManyToOne
    private CursoModel curso;
}
