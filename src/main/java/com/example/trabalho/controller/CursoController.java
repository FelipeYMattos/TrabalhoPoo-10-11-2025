package com.example.trabalho.controller;

import com.example.trabalho.model.AlunoModel;
import com.example.trabalho.model.CursoModel;
import com.example.trabalho.service.AlunoService;
import com.example.trabalho.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/cursos")
public class CursoController {
    @Autowired
    private CursoService service;

    @GetMapping
    public ResponseEntity<List<CursoModel>> getTodosCursos(){
        return ResponseEntity.ok(service.getTodosCursos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoModel> getCursoPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.getPorId(id));
    }

    @PostMapping
    public ResponseEntity<Void> postCurso(@RequestBody CursoModel curso){
        service.postCurso(curso);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCursoPorId(@PathVariable Long id){
        service.deleteCursoPorId(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<CursoModel> updateCursoPorId(@PathVariable Long id, @RequestBody CursoModel curso){
        curso.setId(id);
        return ResponseEntity.ok().body(service.update(curso));
    }

}
