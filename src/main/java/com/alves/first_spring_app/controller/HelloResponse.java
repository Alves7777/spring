package com.alves.first_spring_app.controller;

public class HelloResponse {
    private String nome;
    private String email;
    private Integer id;
    private String filter;

    public HelloResponse(String nome, String email, Integer id, String filter) {
        this.nome = nome;
        this.email = email;
        this.id = id;
        this.filter = filter;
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

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFilter() {
        return filter;
    }

    public void setFilter(String filter) {
        this.filter = filter;
    }

    @Override
    public String toString() {
        return "Nome: " + getNome() + ", Email: " + getEmail() + ", ID: " + getId() + ", Filter: " + getFilter();
    }
}
