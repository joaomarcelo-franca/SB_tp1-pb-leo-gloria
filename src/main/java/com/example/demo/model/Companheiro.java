package com.example.demo.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class Companheiro {
    @NotBlank
    private String name;
    @NotNull
    private Especie especie;
    @PositiveOrZero@NotNull
    private int lealdade;
}
