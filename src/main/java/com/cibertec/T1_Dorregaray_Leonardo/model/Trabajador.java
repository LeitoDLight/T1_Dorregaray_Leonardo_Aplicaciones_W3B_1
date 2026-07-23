package com.cibertec.T1_Dorregaray_Leonardo.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Trabajador {

    private Long id;


    // Not blank para que no llegue en blanquito, si no mi spring lo toma como error y quedo como argentina, spring 1 - leonardo 0
    private String nombres;

    @NotBlank
    private String apellidos;

    @NotBlank
    private String cargo;

    @NotNull
    private Double salario;

    @NotBlank
    private String estado; // Activo o Inactivo
}