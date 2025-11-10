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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public StatusAluno getStatus() {
        return status;
    }

    public void setStatus(StatusAluno status) {
        this.status = status;
    }

    public CursoModel getCurso() {
        return curso;
    }

    public void setCurso(CursoModel curso) {
        this.curso = curso;
    }

    public AlunoModel(Long id, String nome, String matricula, StatusAluno status, CursoModel curso) {
        this.id = id;
        this.nome = nome;
        this.matricula = matricula;
        this.status = status;
        this.curso = curso;
    }

    public AlunoModel() {
    }
}
