package com.example.gadgetrent.Service;

import com.example.gadgetrent.DTO.LineaDetalleDTO;
import com.example.gadgetrent.Entity.LineaDetalle;
import com.example.gadgetrent.Entity.Recibo;
import com.example.gadgetrent.Exception.NotFoundException;
import com.example.gadgetrent.Repository.LineaDetalleRepository;
import com.example.gadgetrent.Repository.ReciboRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Getter
@Setter
public class LineaDetalleService {

    private final LineaDetalleRepository repository;
    private final ReciboRepository reciboRepository;

    public LineaDetalleService(LineaDetalleRepository repository,ReciboRepository reciboRepository){
        this.repository = repository;
        this.reciboRepository = reciboRepository;
    }
    public List<LineaDetalle>listar(){
        return repository.findAll();
    }
    public LineaDetalle buscar(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));
    }
    public LineaDetalle guardar(LineaDetalleDTO dto){

        Recibo recibo = reciboRepository.findById(dto.getReciboId())
                .orElseThrow(()-> new NotFoundException("Recibo no existe: "));

        LineaDetalle lineaDetalle = new LineaDetalle();

        lineaDetalle.setNombre(dto.getNombre());
        lineaDetalle.setDescripcion(dto.getDescripcion());
        lineaDetalle.setSubTotal(dto.getSubTotal());
        lineaDetalle.setRecibo(recibo);
        
        return repository.save(lineaDetalle);
    }
    public void eliminar(Long id){
        LineaDetalle lineaDetalle = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));
        repository.delete(lineaDetalle);
    }
    public LineaDetalle actualizar(Long id,LineaDetalleDTO dto){
        LineaDetalle lineaDetalle = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));

        Recibo recibo = reciboRepository.findById(dto.getReciboId())
                .orElseThrow(()-> new NotFoundException("Recibo no existe: "));

        lineaDetalle.setNombre(dto.getNombre());
        lineaDetalle.setDescripcion(dto.getDescripcion());
        lineaDetalle.setSubTotal(dto.getSubTotal());
        lineaDetalle.setRecibo(recibo);

        return repository.save(lineaDetalle);
    }

}
