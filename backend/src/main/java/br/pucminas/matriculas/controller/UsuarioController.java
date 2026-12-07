package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.model.Secretaria;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.service.UsuarioService;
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
@RequestMapping("/api")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/usuarios")
    public List<Usuario> listar(@RequestParam(required = false) String tipo) {
        return usuarioService.listar(tipo);
    }

    @PostMapping("/alunos")
    public Usuario criarAluno(@RequestBody Aluno aluno) {
        return usuarioService.criar(aluno);
    }

    @PostMapping("/professores")
    public Usuario criarProfessor(@RequestBody Professor professor) {
        return usuarioService.criar(professor);
    }

    @PostMapping("/secretarias")
    public Usuario criarSecretaria(@RequestBody Secretaria secretaria) {
        return usuarioService.criar(secretaria);
    }

    @DeleteMapping("/usuarios/{id}")
    public void remover(@PathVariable String id) {
        usuarioService.remover(id);
    }
}
