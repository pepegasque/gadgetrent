package com.example.gadgetrent.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class Camara extends Articulo {

    private Integer megapixeles;
}
