package com.example.streaming_api;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

@Entity
public class Filme {

    @Id
    private Long id;

    private String titulo;

    private Integer classificacaoEtaria;

    @Enumerated(EnumType.STRING)
    private Genero genero;

    @Enumerated(EnumType.STRING)
    private Plano plano;

    public Filme() {
    }

    public Filme(Long id, String titulo, Integer classificacaoEtaria, Genero genero, Plano plano) {
        this.id = id;
        this.titulo = titulo;
        this.classificacaoEtaria = classificacaoEtaria;
        this.genero = genero;
        this.plano = plano;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Integer getClassificacaoEtaria() {
        return classificacaoEtaria;
    }

    public Genero getGenero() {
        return genero;
    }

    public Plano getPlano() {
        return plano;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setClassificacaoEtaria(Integer classificacaoEtaria) {
        this.classificacaoEtaria = classificacaoEtaria;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }
}