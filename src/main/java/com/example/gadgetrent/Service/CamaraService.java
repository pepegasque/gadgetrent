package com.example.gadgetrent.Service;

import com.example.gadgetrent.DTO.CamaraDTO;
import com.example.gadgetrent.Entity.Camara;
import com.example.gadgetrent.Exception.NotFoundException;
import com.example.gadgetrent.Repository.CamaraRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Setter
@Getter
public class CamaraService {
    private final CamaraRepository repository;

    public CamaraService(CamaraRepository repository){
        this.repository = repository;
    }
    public List<Camara>listar(){
        return repository.findAll();
    }
    public Camara buscar(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));
    }
    public Camara guardar(CamaraDTO dto){

        Camara camara = new Camara();

        camara.setMegapixeles(dto.getMegapixeles());

        return repository.save(camara);
    }
    public void eliminar(Long id){
        Camara camara = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("eliminar: " + id));
        repository.delete(camara);
    }
    public Camara actualizar(Long id,CamaraDTO dto){
        Camara camara = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));
        camara.setMegapixeles(dto.getMegapixeles());
        return repository.save(camara);
    }
}
