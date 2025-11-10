package com.example.trabalho.service;

import com.example.trabalho.model.AlunoModel;
import com.example.trabalho.repository.AlunoRepository;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository repository;

    public List<AlunoModel> getTodosAlunos(){
        return repository.findAll();
    }

    public AlunoModel getPorId(Long id){
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Erro ao achar aluno.")
        );
    }

    public void postAluno(AlunoModel aluno){
        repository.save(aluno);
    }

    public void deleteAlunoPorId(Long id){
        repository.deleteById(id);
    }


    public AlunoModel update(AlunoModel aluno){
        Optional<AlunoModel> novoAluno = repository.findById(aluno.getId());
        updateAluno(novoAluno, aluno);
        return repository.save(novoAluno.get());
    }

    public void updateAluno(Optional<AlunoModel> novoAluno, AlunoModel aluno){
        novoAluno.get().setNome(aluno.getNome());
        novoAluno.get().setMatricula(aluno.getMatricula());
        novoAluno.get().setStatus(aluno.getStatus());
        novoAluno.get().setCurso(aluno.getCurso());

    }

}
