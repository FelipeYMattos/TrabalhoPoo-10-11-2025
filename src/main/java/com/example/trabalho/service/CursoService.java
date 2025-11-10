package com.example.trabalho.service;

import com.example.trabalho.model.AlunoModel;
import com.example.trabalho.model.CursoModel;
import com.example.trabalho.repository.AlunoRepository;
import com.example.trabalho.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository repository;

    public List<CursoModel> getTodosCursos(){
        return repository.findAll();
    }

    public CursoModel getPorId(Long id){
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Erro ao achar aluno.")
        );
    }

    public void postCurso(CursoModel curso){
        repository.save(curso);
    }

    public void deleteCursoPorId(Long id){
        repository.deleteById(id);
    }


    public CursoModel update(CursoModel curso){
        Optional<CursoModel> novoCurso = repository.findById(curso.getId());
        updateCurso(novoCurso, curso);
        return repository.save(novoCurso.get());
    }

        public void updateCurso(Optional<CursoModel> novoCurso, CursoModel curso){
        novoCurso.get().setNome(curso.getNome());
        novoCurso.get().setCargaHoraria(curso.getCargaHoraria());
    }

}
