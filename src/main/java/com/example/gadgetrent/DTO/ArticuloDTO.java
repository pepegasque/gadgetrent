package com.example.gadgetrent.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class ArticuloDTO {

    private Long id;

    @NotBlank
    private String nombre;

    @Positive
    @NotNull
    private Integer codigoInventario;

    @NotBlank
    private String marca;

    @PositiveOrZero
    @NotNull
    private BigDecimal costoBaseDiario;
}
