package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;
    private final MatriculaRepository matriculaRepository;
    private final UsuarioRepository usuarioRepository;
    private final PeriodoService periodoService;

    public DisciplinaService(DisciplinaRepository disciplinaRepository, MatriculaRepository matriculaRepository,
            UsuarioRepository usuarioRepository, PeriodoService periodoService) {
        this.disciplinaRepository = disciplinaRepository;
        this.matriculaRepository = matriculaRepository;
        this.usuarioRepository = usuarioRepository;
        this.periodoService = periodoService;
    }

    public List<Disciplina> listar(String professorId) {
        List<Disciplina> lista = professorId == null
                ? disciplinaRepository.findAll()
                : disciplinaRepository.findByProfessorId(professorId);
        for (Disciplina d : lista) {
            d.setInscritos(contarInscritos(d.getId()));
        }
        return lista;
    }

    public Disciplina buscar(String id) {
        Disciplina d = disciplinaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Disciplina não encontrada"));
        d.setInscritos(contarInscritos(id));
        return d;
    }

    public Disciplina salvar(Disciplina disciplina) {
        return disciplinaRepository.save(disciplina);
    }

    public void remover(String id) {
        disciplinaRepository.deleteById(id);
    }

    // usado pelo professor pra ver quem está matriculado
    public List<Usuario> alunosMatriculados(String disciplinaId) {
        List<Usuario> alunos = new ArrayList<>();
        PeriodoMatricula periodo = periodoService.atual();
        if (periodo == null) {
            return alunos;
        }
        for (Matricula m : matriculaRepository.findByDisciplinaIdAndSemestre(disciplinaId, periodo.getSemestre())) {
            usuarioRepository.findById(m.getAlunoId()).ifPresent(alunos::add);
        }
        return alunos;
    }

    private long contarInscritos(String disciplinaId) {
        PeriodoMatricula periodo = periodoService.atual();
        if (periodo == null) {
            return 0;
        }
        return matriculaRepository.countByDisciplinaIdAndSemestre(disciplinaId, periodo.getSemestre());
    }
}
