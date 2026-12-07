package br.pucminas.matriculas.model;

import java.time.LocalDateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("cobrancas")
public class Cobranca {

    @Id
    private String id;
    private String alunoId;
    private String semestre;
    private double valorTotal;
    private LocalDateTime atualizadaEm;

    public Cobranca() {
    }

    public Cobranca(String alunoId, String semestre) {
        this.alunoId = alunoId;
        this.semestre = semestre;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAlunoId() { return alunoId; }
    public void setAlunoId(String alunoId) { this.alunoId = alunoId; }
    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    public LocalDateTime getAtualizadaEm() { return atualizadaEm; }
    public void setAtualizadaEm(LocalDateTime atualizadaEm) { this.atualizadaEm = atualizadaEm; }
}
