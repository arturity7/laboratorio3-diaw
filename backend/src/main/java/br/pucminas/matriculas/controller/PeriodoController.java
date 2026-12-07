package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.service.PeriodoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/periodo")
public class PeriodoController {

    public record AbrirRequest(String semestre) {
    }

    private final PeriodoService periodoService;

    public PeriodoController(PeriodoService periodoService) {
        this.periodoService = periodoService;
    }

    @GetMapping
    public PeriodoMatricula atual() {
        return periodoService.atual();
    }

    @PostMapping("/abrir")
    public PeriodoMatricula abrir(@RequestBody AbrirRequest req) {
        return periodoService.abrir(req.semestre());
    }

    @PostMapping("/encerrar")
    public PeriodoMatricula encerrar() {
        return periodoService.encerrar();
    }
}
