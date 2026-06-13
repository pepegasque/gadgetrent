package com.example.gadgetrent.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LaptopDTO {

    @Positive
    @NotNull
    private Integer ram;

}
