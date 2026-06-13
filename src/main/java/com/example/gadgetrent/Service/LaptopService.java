package com.example.gadgetrent.Service;

import com.example.gadgetrent.DTO.LaptopDTO;
import com.example.gadgetrent.Entity.Laptop;
import com.example.gadgetrent.Exception.NotFoundException;
import com.example.gadgetrent.Repository.LaptopRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Getter
@Setter
public class LaptopService {

    private final LaptopRepository repository;

    public LaptopService(LaptopRepository repository){
        this.repository = repository;
    }
    public List<Laptop>listar(){
        return repository.findAll();
    }
    public Laptop buscar(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));
    }
    public Laptop guardar(LaptopDTO dto){
        Laptop laptop = new Laptop();

        laptop.setRam(dto.getRam());

        return repository.save(laptop);
    }
    public void eliminar(Long id){
        Laptop laptop = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("eliminar: " + id));
        repository.delete(laptop);
    }
    public Laptop actualizar(Long id, LaptopDTO dto){
        Laptop laptop = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));

        laptop.setRam(dto.getRam());

        return repository.save(laptop);
    }
}
