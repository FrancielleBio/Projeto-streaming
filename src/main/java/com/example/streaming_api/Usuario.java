package com.example.streaming_api;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

@Entity
public class Usuario {

    @Id
    private Long id;

    private String nome;

    private Integer idade;

    private Boolean assinante;

    private Boolean permissaoFilmeAdulto;

    @Enumerated(EnumType.STRING)
    private PerfilUsuario perfil;

    @Enumerated(EnumType.STRING)
    private Plano plano;

    public Usuario() {
    }

    public Usuario(Long id, String nome, Integer idade, Boolean assinante,
                   Boolean permissaoFilmeAdulto, PerfilUsuario perfil, Plano plano) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.assinante = assinante;
        this.permissaoFilmeAdulto = permissaoFilmeAdulto;
        this.perfil = perfil;
        this.plano = plano;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public Boolean getAssinante() {
        return assinante;
    }

    public Boolean getPermissaoFilmeAdulto() {
        return permissaoFilmeAdulto;
    }

    public PerfilUsuario getPerfil() {
        return perfil;
    }

    public Plano getPlano() {
        return plano;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public void setAssinante(Boolean assinante) {
        this.assinante = assinante;
    }

    public void setPermissaoFilmeAdulto(Boolean permissaoFilmeAdulto) {
        this.permissaoFilmeAdulto = permissaoFilmeAdulto;
    }

    public void setPerfil(PerfilUsuario perfil) {
        this.perfil = perfil;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }
}