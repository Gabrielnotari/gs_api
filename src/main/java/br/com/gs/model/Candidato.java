package br.com.gs.model;

public class Candidato {

    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String areaAtuacao;
    private int anosExperiencia;
    private String formacao;

    public Candidato(int id, String nome, String email, String telefone, String areaAtuacao, int anosExperiencia, String formacao) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.areaAtuacao = areaAtuacao;
        this.anosExperiencia = anosExperiencia;
        this.formacao = formacao;
    }

    public Candidato(String nome, String email, String telefone, String areaAtuacao, int anosExperiencia, String formacao) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.areaAtuacao = areaAtuacao;
        this.anosExperiencia = anosExperiencia;
        this.formacao = formacao;
    }

    public Candidato(){

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getAreaAtuacao() {
        return areaAtuacao;
    }

    public void setAreaAtuacao(String areaAtuacao) {
        this.areaAtuacao = areaAtuacao;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        this.anosExperiencia = anosExperiencia;
    }

    public String getFormacao() {
        return formacao;
    }

    public void setFormacao(String formacao) {
        this.formacao = formacao;
    }

}
