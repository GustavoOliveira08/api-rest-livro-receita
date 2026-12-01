package com.dt2.livroreceita.Entities;

import jakarta.persistence.*;

@Entity
public class Observacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Lob // Indica que é um objeto grande de texto (Large Object)
    @Column(columnDefinition = "TEXT", nullable = false)
    private String texto;

    public Observacao(int id, String texto) {
        this.id = id;
        this.texto = texto;
    }

    public Observacao(String texto) {
        this.texto = texto;
    }

    public int getId() {
        return id;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }
}
