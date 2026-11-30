package edu.curso.model;

import java.time.LocalDate;

public class Cliente {
    
    private long id;
    private String nome;
    private String email;
    private LocalDate nascimento;


    public Cliente(){

        this("", "", null);
    }


    public Cliente( String nome, String email, LocalDate nascimento){

        setNome(nome);
        setEmail(email);
        setNascimento(nascimento);
    }



    public long getId() {
        return id;
    }



    public void setId(long id) {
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



    public LocalDate getNascimento() {
        return nascimento;
    }



    public void setNascimento(LocalDate nascimento) {
        this.nascimento = nascimento;
    }


    @Override
    public String toString() {
        return "Cliente [id=" + id + ", nome=" + nome + ", email=" + email + ", nascimento=" + nascimento + "]";
    }

    

    
}
