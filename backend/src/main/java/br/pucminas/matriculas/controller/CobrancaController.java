package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.model.Cobranca;
import br.pucminas.matriculas.service.CobrancaService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cobrancas")
public class CobrancaController {

    private final CobrancaService cobrancaService;

    public CobrancaController(CobrancaService cobrancaService) {
        this.cobrancaService = cobrancaService;
    }

    @GetMapping
    public List<Cobranca> listar(@RequestParam(required = false) String alunoId) {
        return cobrancaService.listar(alunoId);
    }
}
