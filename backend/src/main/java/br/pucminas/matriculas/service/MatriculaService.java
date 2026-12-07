package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.model.StatusDisciplina;
import br.pucminas.matriculas.model.TipoMatricula;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.repository.MatriculaRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class MatriculaService {

    private static final int MAX_OBRIGATORIAS = 4;
    private static final int MAX_OPTATIVAS = 2;

    private final MatriculaRepository matriculaRepository;
    private final DisciplinaService disciplinaService;
    private final PeriodoService periodoService;
    private final UsuarioService usuarioService;
    private final CobrancaService cobrancaService;

    public MatriculaService(MatriculaRepository matriculaRepository, DisciplinaService disciplinaService,
            PeriodoService periodoService, UsuarioService usuarioService, CobrancaService cobrancaService) {
        this.matriculaRepository = matriculaRepository;
        this.disciplinaService = disciplinaService;
        this.periodoService = periodoService;
        this.usuarioService = usuarioService;
        this.cobrancaService = cobrancaService;
    }

    public Matricula matricular(String alunoId, String disciplinaId, TipoMatricula tipo) {
        PeriodoMatricula periodo = periodoService.periodoAberto();
        String semestre = periodo.getSemestre();

        Usuario usuario = usuarioService.buscar(alunoId);
        if (!(usuario instanceof Aluno aluno)) {
            throw erro("Só alunos podem se matricular");
        }
        if (tipo == null) {
            throw erro("Escolha se é obrigatória ou optativa");
        }

        Disciplina disciplina = disciplinaService.buscar(disciplinaId);
        if (aluno.getCursoId() != null && !aluno.getCursoId().equals(disciplina.getCursoId())) {
            throw erro("Essa disciplina não é do seu curso");
        }
        if (disciplina.getStatus() != StatusDisciplina.ABERTA) {
            throw erro("Essa disciplina não está aceitando matrículas");
        }
        if (disciplina.estaCheia()) {
            throw erro("Disciplina lotada (máximo de " + Disciplina.MAX_ALUNOS + " alunos)");
        }
        if (matriculaRepository.existsByAlunoIdAndDisciplinaIdAndSemestre(alunoId, disciplinaId, semestre)) {
            throw erro("Você já está matriculado nessa disciplina");
        }

        long qtd = matriculaRepository.countByAlunoIdAndSemestreAndTipo(alunoId, semestre, tipo);
        int limite = tipo == TipoMatricula.OBRIGATORIA ? MAX_OBRIGATORIAS : MAX_OPTATIVAS;
        if (qtd >= limite) {
            throw erro("Limite de " + limite + " disciplinas " + tipo.name().toLowerCase() + "s atingido");
        }

        Matricula matricula = matriculaRepository.save(new Matricula(alunoId, disciplinaId, tipo, semestre));
        cobrancaService.notificar(alunoId, semestre);
        return matricula;
    }

    public void cancelar(String matriculaId) {
        PeriodoMatricula periodo = periodoService.periodoAberto();
        Matricula matricula = matriculaRepository.findById(matriculaId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Matrícula não encontrada"));
        if (!matricula.getSemestre().equals(periodo.getSemestre())) {
            throw erro("Só dá pra cancelar matrícula do período atual");
        }
        matriculaRepository.delete(matricula);
        cobrancaService.notificar(matricula.getAlunoId(), matricula.getSemestre());
    }

    public List<Matricula> listarDoAluno(String alunoId) {
        return matriculaRepository.findByAlunoId(alunoId);
    }

    private ResponseStatusException erro(String msg) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, msg);
    }
}
