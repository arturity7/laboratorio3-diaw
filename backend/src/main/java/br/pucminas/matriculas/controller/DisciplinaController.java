package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.service.DisciplinaService;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/disciplinas")
public class DisciplinaController {

    private final DisciplinaService disciplinaService;

    public DisciplinaController(DisciplinaService disciplinaService) {
        this.disciplinaService = disciplinaService;
    }

    @GetMapping
    public List<Disciplina> listar(@RequestParam(required = false) String professorId) {
        return disciplinaService.listar(professorId);
    }

    @PostMapping
    public Disciplina criar(@RequestBody Disciplina disciplina) {
        return disciplinaService.salvar(disciplina);
    }

    @DeleteMapping("/{id}")
    public void remover(@PathVariable String id) {
        disciplinaService.remover(id);
    }

    @GetMapping("/{id}/alunos")
    public List<Usuario> alunos(@PathVariable String id) {
        return disciplinaService.alunosMatriculados(id);
    }
}
