package com.example.trabalho.controller;

import com.example.trabalho.model.AlunoModel;
import com.example.trabalho.service.AlunoService;
import io.swagger.models.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping ("/alunos")
@RestController
public class AlunoController {

    @Autowired
    private AlunoService service;

    @GetMapping
    public ResponseEntity<List<AlunoModel>>getTodosAlunos(){
        return ResponseEntity.ok(service.getTodosAlunos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlunoModel> getAlunoPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.getPorId(id));
    }

    @PostMapping
    public ResponseEntity<Void> postAluno(@RequestBody AlunoModel aluno){
        service.postAluno(aluno);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAlunoPorId(@PathVariable Long id){
        service.deleteAlunoPorId(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlunoModel> updateAlunoPorId(@PathVariable Long id, @RequestBody AlunoModel aluno){
        aluno.setId(id);
        return ResponseEntity.ok().body(service.update(aluno));
    }



}
