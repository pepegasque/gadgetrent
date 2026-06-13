package com.example.gadgetrent.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Setter
@Getter
public class Recibo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private LocalDate fecha;

    @OneToMany(mappedBy = "recibo",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LineaDetalle>lineaDetalle;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
}
