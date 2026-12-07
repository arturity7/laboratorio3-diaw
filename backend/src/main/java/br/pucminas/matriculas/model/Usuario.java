package br.pucminas.matriculas.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

// Todos os usuarios ficam na mesma colecao, o campo "tipo" diz quem é quem
@Document("usuarios")
public abstract class Usuario {

    @Id
    private String id;
    private String nome;
    @Indexed(unique = true)
    private String login;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // nao devolve a senha no JSON
    private String senha;
    private String tipo;

    public Usuario() {
    }

    public Usuario(String nome, String login, String senha, String tipo) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
        this.tipo = tipo;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}
