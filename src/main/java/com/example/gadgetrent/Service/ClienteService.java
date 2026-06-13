package com.example.gadgetrent.Service;

import com.example.gadgetrent.DTO.ClienteDTO;
import com.example.gadgetrent.Entity.Cliente;
import com.example.gadgetrent.Exception.NotFoundException;
import com.example.gadgetrent.Repository.ClienteRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Getter
@Setter
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository){
        this.repository = repository;
    }
    public List<Cliente>listar(){
        return repository.findAll();
    }
    public Cliente buscar(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));
    }
    public Cliente guardar(ClienteDTO dto){
        Cliente cliente = new Cliente();

        cliente.setNombre(dto.getNombre());
        cliente.setDocumento(dto.getDocumento());
        return repository.save(cliente);
    }
    public void eliminar(Long id){
        Cliente cliente = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("eliminar: " + id));
        repository.delete(cliente);
    }
    public Cliente actualizar(Long id,ClienteDTO dto){
        Cliente cliente = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));

        cliente.setNombre(dto.getNombre());
        cliente.setDocumento(dto.getDocumento());

        return repository.save(cliente);
    }
}
