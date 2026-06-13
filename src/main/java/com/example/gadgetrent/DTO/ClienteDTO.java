package com.example.gadgetrent.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ClienteDTO {

    private Long id;

    @NotBlank
    private String nombre;

    @NotBlank
    private String documento;
}
