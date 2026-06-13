package com.example.gadgetrent.Repository;

import com.example.gadgetrent.Entity.Laptop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaptopRepository extends JpaRepository<Laptop,Long> {
}
