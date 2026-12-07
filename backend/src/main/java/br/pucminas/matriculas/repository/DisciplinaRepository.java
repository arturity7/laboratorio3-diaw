package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Disciplina;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DisciplinaRepository extends MongoRepository<Disciplina, String> {
    List<Disciplina> findByProfessorId(String professorId);
    List<Disciplina> findByCursoId(String cursoId);
}
