package br.pucminas.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("disciplinas")
public class Disciplina {

    public static final int MIN_ALUNOS = 3;
    public static final int MAX_ALUNOS = 60;

    @Id
    private String id;
    private String nome;
    private int creditos;
    private double valor;
    private String cursoId;
    private String professorId;
    private StatusDisciplina status = StatusDisciplina.ABERTA;

    @Transient // nao salva no banco, é calculado na hora
    private long inscritos;

    public Disciplina() {
    }

    public boolean estaCheia() {
        return inscritos >= MAX_ALUNOS;
    }

    public boolean podeAtivar() {
        return inscritos >= MIN_ALUNOS;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getCreditos() { return creditos; }
    public void setCreditos(int creditos) { this.creditos = creditos; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    public String getCursoId() { return cursoId; }
    public void setCursoId(String cursoId) { this.cursoId = cursoId; }
    public String getProfessorId() { return professorId; }
    public void setProfessorId(String professorId) { this.professorId = professorId; }
    public StatusDisciplina getStatus() { return status; }
    public void setStatus(StatusDisciplina status) { this.status = status; }
    public long getInscritos() { return inscritos; }
    public void setInscritos(long inscritos) { this.inscritos = inscritos; }
}
