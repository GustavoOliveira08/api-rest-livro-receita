package com.dt2.livroreceita.Entities;

import jakarta.persistence.*;

@Entity
public class Receitas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nome;
    private String porcao;
    private String tempo_preparo;
    private String modo_preparo;
    private String image;

    @ManyToMany
    @JoinColumn(name ="categoria_id", nullable = false)
    private Categoria categoria;

    public Receitas(){}

    public Receitas(int id, String nome, String porcao, String tempo_preparo, String modo_preparo, Categoria categoria, String image) {
        this.id = id;
        this.nome = nome;
        this.porcao = porcao;
        this.tempo_preparo = tempo_preparo;
        this.modo_preparo = modo_preparo;
        this.categoria = categoria;
        this.image = image;
    }

    public Receitas(String nome, String porcao, String tempo_preparo, String modo_preparo, Categoria categoria, String image) {
        this.nome = nome;
        this.porcao = porcao;
        this.tempo_preparo = tempo_preparo;
        this.modo_preparo = modo_preparo;
        this.categoria = categoria;
        this.image = image;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getPorcao() {
        return porcao;
    }

    public String getImage() {
        return image;
    }

    public String getTempo_preparo() {
        return tempo_preparo;
    }

    public String getModo_preparo() {
        return modo_preparo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPorcao(String porcao) {
        this.porcao = porcao;
    }

    public void setTempo_preparo(String tempo_preparo) {
        this.tempo_preparo = tempo_preparo;
    }

    public void setModo_preparo(String modo_preparo) {
        this.modo_preparo = modo_preparo;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
