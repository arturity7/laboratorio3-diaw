package br.pucminas.matriculas.model;

public class Professor extends Usuario {

    public Professor() {
        setTipo("PROFESSOR");
    }

    public Professor(String nome, String login, String senha) {
        super(nome, login, senha, "PROFESSOR");
    }
}
