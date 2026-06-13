package com.example.gadgetrent.Service;

import com.example.gadgetrent.DTO.ArticuloDTO;
import com.example.gadgetrent.Entity.Articulo;
import com.example.gadgetrent.Exception.NotFoundException;
import com.example.gadgetrent.Repository.ArticuloRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Setter
@Getter
public class ArticuloService {

    private final ArticuloRepository repository;

    public ArticuloService(ArticuloRepository repository){
        this.repository = repository;
    }
    public List<Articulo>listar(){
        return repository.findAll();
    }
    public Articulo buscar(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));
    }
    public void eliminar(Long id){
        Articulo articulo = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("eliminar: " + id));
        repository.delete(articulo);
    }
    public Articulo actualizar(Long id, ArticuloDTO dto){
        Articulo articulo = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));
        articulo.setNombre(dto.getNombre());
        articulo.setCodigoInventario(dto.getCodigoInventario());
        articulo.setMarca(dto.getMarca());
        articulo.setCostoBaseDiario(dto.getCostoBaseDiario());

        return repository.save(articulo);
    }
}
