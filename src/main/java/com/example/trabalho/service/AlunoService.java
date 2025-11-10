package com.example.trabalho.service;

import com.example.trabalho.model.AlunoModel;
import com.example.trabalho.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public void putPorId(Long id, AlunoModel aluno){

    }

}
