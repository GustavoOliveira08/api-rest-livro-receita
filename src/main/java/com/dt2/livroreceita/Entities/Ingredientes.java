package com.dt2.livroreceita.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ingredientes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nome;
    private String image;
    private String unidade;

    public Ingredientes(){}

    public Ingredientes(int id, String nome, String unidade, String image) {
        this.id = id;
        this.nome = nome;
        this.unidade = unidade;
        this.image = image;
    }

    public Ingredientes(String nome, String unidade, String image) {
        this.nome = nome;
        this.unidade = unidade;
        this.image = image;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getUnidade() {
        return unidade;
    }

    public String getImage() {
        return image;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
