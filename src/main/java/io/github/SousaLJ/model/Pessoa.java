package io.github.SousaLJ.model;

public class Pessoa {

    private String nome;
    private Integer idade;
    private String cpf;
    private String curso;

    // CONSTRUTOR VAZIO
    public Pessoa() {
    }

    // opcional: construtor completo
    public Pessoa(
            String nome,
            Integer idade,
            String cpf,
            String curso
    ){
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.curso = curso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
}