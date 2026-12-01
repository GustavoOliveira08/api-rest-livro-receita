package com.dt2.livroreceita.Entities;

import jakarta.persistence.*;

@Entity
public class ReceitaIngredientes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private float quantidade;

    @ManyToMany
    @JoinColumn(name ="receita_id", nullable = false)
    private Receitas receita;
    @ManyToMany
    @JoinColumn(name ="ingrediente_id", nullable = false)
    private Ingredientes ingrediente;

    public ReceitaIngredientes(){}

    public ReceitaIngredientes(int id, float quantidade, Receitas receita, Ingredientes ingrediente) {
        this.id = id;
        this.quantidade = quantidade;
        this.receita = receita;
        this.ingrediente = ingrediente;
    }

    public ReceitaIngredientes(float quantidade, Receitas receita, Ingredientes ingrediente) {
        this.quantidade = quantidade;
        this.receita = receita;
        this.ingrediente = ingrediente;
    }

    public int getId() {
        return id;
    }

    public float getQuantidade() {
        return quantidade;
    }

    public Receitas getReceita() {
        return receita;
    }

    public Ingredientes getIngrediente() {
        return ingrediente;
    }

    public void setQuantidade(float quantidade) {
        this.quantidade = quantidade;
    }

    public void setReceita(Receitas receita) {
        this.receita = receita;
    }

    public void setIngrediente(Ingredientes ingrediente) {
        this.ingrediente = ingrediente;
    }
}
