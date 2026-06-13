package com.example.gadgetrent.Repository;

import com.example.gadgetrent.Entity.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticuloRepository extends JpaRepository<Articulo,Long> {
}
