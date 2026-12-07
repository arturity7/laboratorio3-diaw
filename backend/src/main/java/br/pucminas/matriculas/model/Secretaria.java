package br.pucminas.matriculas.model;

public class Secretaria extends Usuario {

    public Secretaria() {
        setTipo("SECRETARIA");
    }

    public Secretaria(String nome, String login, String senha) {
        super(nome, login, senha, "SECRETARIA");
    }
}
