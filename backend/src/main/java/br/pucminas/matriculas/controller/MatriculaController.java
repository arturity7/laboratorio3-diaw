package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.TipoMatricula;
import br.pucminas.matriculas.service.MatriculaService;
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
@RequestMapping("/api/matriculas")
public class MatriculaController {

    public record MatriculaRequest(String alunoId, String disciplinaId, TipoMatricula tipo) {
    }

    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    @GetMapping
    public List<Matricula> listar(@RequestParam String alunoId) {
        return matriculaService.listarDoAluno(alunoId);
    }

    @PostMapping
    public Matricula matricular(@RequestBody MatriculaRequest req) {
        return matriculaService.matricular(req.alunoId(), req.disciplinaId(), req.tipo());
    }

    @DeleteMapping("/{id}")
    public void cancelar(@PathVariable String id) {
        matriculaService.cancelar(id);
    }
}
