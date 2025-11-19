package br.com.gs.model;

import java.math.BigDecimal;

public class Vaga {
    private int id;
    private String tituloVaga;
    private String area;
    private String Senioridade;
    private int anosExperiencia;
    private BigDecimal salario;
    private String status;
    private String descricaoVaga;

    public Vaga(int id, String tituloVaga, String area, String senioridade, int anosExperiencia, BigDecimal salario, String status, String descricaoVaga) {
        this.id = id;
        this.tituloVaga = tituloVaga;
        this.area = area;
        Senioridade = senioridade;
        this.anosExperiencia = anosExperiencia;
        this.salario = salario;
        this.status = status;
        this.descricaoVaga = descricaoVaga;
    }

    public Vaga(){

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTituloVaga() {
        return tituloVaga;
    }

    public void setTituloVaga(String tituloVaga) {
        this.tituloVaga = tituloVaga;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getSenioridade() {
        return Senioridade;
    }

    public void setSenioridade(String senioridade) {
        Senioridade = senioridade;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        this.anosExperiencia = anosExperiencia;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescricaoVaga() {
        return descricaoVaga;
    }

    public void setDescricaoVaga(String descricaoVaga) {
        this.descricaoVaga = descricaoVaga;
    }
}
