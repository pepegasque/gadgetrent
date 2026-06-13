package com.example.gadgetrent.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class ReciboDTO {

    private Long id;

    @NotBlank
    private String nombre;

    @NotNull
    private LocalDate fecha;

    @NotNull
    private Long clienteId;
}
