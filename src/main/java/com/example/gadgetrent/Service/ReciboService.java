package com.example.gadgetrent.Service;

import com.example.gadgetrent.DTO.ReciboDTO;
import com.example.gadgetrent.Entity.Cliente;
import com.example.gadgetrent.Entity.Recibo;
import com.example.gadgetrent.Exception.NotFoundException;
import com.example.gadgetrent.Repository.ClienteRepository;
import com.example.gadgetrent.Repository.ReciboRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Getter
@Setter
public class ReciboService {

    private final ReciboRepository repository;
    private final ClienteRepository clienteRepository;

    public ReciboService(ReciboRepository repository,ClienteRepository clienteRepository){
        this.repository = repository;
        this.clienteRepository = clienteRepository;
    }
    public List<Recibo>listar(){
        return repository.findAll();
    }
    public Recibo buscar(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new NotFoundException("Recibo no existe: " + id));
    }
    public Recibo guardar(ReciboDTO dto){
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(()-> new NotFoundException("Cliente no existe: "));

        Recibo recibo = new Recibo();

        recibo.setId(dto.getId());
        recibo.setNombre(dto.getNombre());
        recibo.setFecha(dto.getFecha());
        recibo.setId(dto.getClienteId());

        return repository.save(recibo);
    }
    public void eliminar(Long id){
        Recibo recibo = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("Recibo no existe: " + id));
        repository.delete(recibo);
    }
    public Recibo actualizar(Long id, ReciboDTO dto){
        Recibo recibo = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("Recibo no existe: " + id));

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(()-> new NotFoundException("Cliente no existe: "));

        recibo.setId(dto.getId());
        recibo.setNombre(dto.getNombre());
        recibo.setFecha(dto.getFecha());
        recibo.setId(dto.getClienteId());

        return repository.save(recibo);
    }
}
