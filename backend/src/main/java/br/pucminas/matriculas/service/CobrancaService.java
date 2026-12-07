package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Cobranca;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.StatusDisciplina;
import br.pucminas.matriculas.repository.CobrancaRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

// Faz o papel do "sistema de cobranças" que é avisado quando o aluno se matricula
@Service
public class CobrancaService {

    private final CobrancaRepository cobrancaRepository;
    private final MatriculaRepository matriculaRepository;
    private final DisciplinaRepository disciplinaRepository;

    public CobrancaService(CobrancaRepository cobrancaRepository, MatriculaRepository matriculaRepository,
            DisciplinaRepository disciplinaRepository) {
        this.cobrancaRepository = cobrancaRepository;
        this.matriculaRepository = matriculaRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    public void notificar(String alunoId, String semestre) {
        Cobranca cobranca = cobrancaRepository.findByAlunoIdAndSemestre(alunoId, semestre)
                .orElse(new Cobranca(alunoId, semestre));

        double total = 0;
        for (Matricula m : matriculaRepository.findByAlunoIdAndSemestre(alunoId, semestre)) {
            Disciplina d = disciplinaRepository.findById(m.getDisciplinaId()).orElse(null);
            if (d != null && d.getStatus() != StatusDisciplina.CANCELADA) {
                total += d.getValor();
            }
        }

        cobranca.setValorTotal(total);
        cobranca.setAtualizadaEm(LocalDateTime.now());
        cobrancaRepository.save(cobranca);
    }

    public List<Cobranca> listar(String alunoId) {
        if (alunoId == null) {
            return cobrancaRepository.findAll();
        }
        return cobrancaRepository.findByAlunoId(alunoId);
    }
}
