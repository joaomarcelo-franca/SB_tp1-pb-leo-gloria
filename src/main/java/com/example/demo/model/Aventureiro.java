package com.example.demo.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Aventureiro {
    private Long id;
    @NotBlank
    private String nome;
    @NotNull
    private Classe classe;
    @Positive@NotNull
    private int nivel;
    private Boolean ativo;
    private Companheiro companheiro;

    private static Long lastId = 0L;

    public Aventureiro(String nome, Classe classe, int nivel, Companheiro companheiro) {
        this.id = ++lastId;
        this.nome = nome;
        this.classe = classe;
        this.nivel = nivel;
        this.ativo = true;
        this.companheiro = companheiro;
    }
}


