package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.TipoMatricula;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MatriculaRepository extends MongoRepository<Matricula, String> {
    List<Matricula> findByAlunoId(String alunoId);
    List<Matricula> findByAlunoIdAndSemestre(String alunoId, String semestre);
    List<Matricula> findByDisciplinaIdAndSemestre(String disciplinaId, String semestre);
    List<Matricula> findBySemestre(String semestre);
    long countByDisciplinaIdAndSemestre(String disciplinaId, String semestre);
    long countByAlunoIdAndSemestreAndTipo(String alunoId, String semestre, TipoMatricula tipo);
    boolean existsByAlunoIdAndDisciplinaIdAndSemestre(String alunoId, String disciplinaId, String semestre);
}
