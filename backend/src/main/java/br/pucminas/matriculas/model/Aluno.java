package br.pucminas.matriculas.model;

public class Aluno extends Usuario {

    private String matricula;
    private String cursoId;

    public Aluno() {
        setTipo("ALUNO");
    }

    public Aluno(String nome, String login, String senha, String matricula, String cursoId) {
        super(nome, login, senha, "ALUNO");
        this.matricula = matricula;
        this.cursoId = cursoId;
    }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getCursoId() { return cursoId; }
    public void setCursoId(String cursoId) { this.cursoId = cursoId; }
}
