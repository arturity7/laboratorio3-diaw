package br.pucminas.matriculas.model;

import java.time.LocalDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("periodos")
public class PeriodoMatricula {

    @Id
    private String id;
    private String semestre;
    private LocalDate inicio;
    private LocalDate fim;
    private boolean aberto;

    public PeriodoMatricula() {
    }

    public PeriodoMatricula(String semestre) {
        this.semestre = semestre;
        this.inicio = LocalDate.now();
        this.aberto = true;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }
    public LocalDate getInicio() { return inicio; }
    public void setInicio(LocalDate inicio) { this.inicio = inicio; }
    public LocalDate getFim() { return fim; }
    public void setFim(LocalDate fim) { this.fim = fim; }
    public boolean isAberto() { return aberto; }
    public void setAberto(boolean aberto) { this.aberto = aberto; }
}
