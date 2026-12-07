package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.model.StatusDisciplina;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.PeriodoMatriculaRepository;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PeriodoService {

    private final PeriodoMatriculaRepository periodoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final MatriculaRepository matriculaRepository;
    private final CobrancaService cobrancaService;

    public PeriodoService(PeriodoMatriculaRepository periodoRepository, DisciplinaRepository disciplinaRepository,
            MatriculaRepository matriculaRepository, CobrancaService cobrancaService) {
        this.periodoRepository = periodoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.matriculaRepository = matriculaRepository;
        this.cobrancaService = cobrancaService;
    }

    // ultimo periodo criado (pode estar aberto ou fechado)
    public PeriodoMatricula atual() {
        return periodoRepository.findTopByOrderByIdDesc().orElse(null);
    }

    public PeriodoMatricula periodoAberto() {
        return periodoRepository.findFirstByAbertoTrue()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não tem período de matrículas aberto"));
    }

    public PeriodoMatricula abrir(String semestre) {
        if (periodoRepository.findFirstByAbertoTrue().isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe um período aberto");
        }
        if (semestre == null || semestre.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe o semestre");
        }
        // semestre novo: todas as disciplinas voltam a aceitar matricula
        for (Disciplina d : disciplinaRepository.findAll()) {
            d.setStatus(StatusDisciplina.ABERTA);
            disciplinaRepository.save(d);
        }
        return periodoRepository.save(new PeriodoMatricula(semestre));
    }

    public PeriodoMatricula encerrar() {
        PeriodoMatricula periodo = periodoAberto();
        periodo.setAberto(false);
        periodo.setFim(LocalDate.now());

        // regra: so fica ativa se tiver pelo menos 3 alunos
        for (Disciplina d : disciplinaRepository.findAll()) {
            d.setInscritos(matriculaRepository.countByDisciplinaIdAndSemestre(d.getId(), periodo.getSemestre()));
            d.setStatus(d.podeAtivar() ? StatusDisciplina.ATIVA : StatusDisciplina.CANCELADA);
            disciplinaRepository.save(d);
        }

        // recalcula as cobrancas, porque disciplina cancelada nao é cobrada
        Set<String> alunos = new HashSet<>();
        for (Matricula m : matriculaRepository.findBySemestre(periodo.getSemestre())) {
            alunos.add(m.getAlunoId());
        }
        for (String alunoId : alunos) {
            cobrancaService.notificar(alunoId, periodo.getSemestre());
        }

        return periodoRepository.save(periodo);
    }
}
