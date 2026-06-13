package com.example.gadgetrent.Controller;

import com.example.gadgetrent.DTO.CamaraDTO;
import com.example.gadgetrent.DTO.ClienteDTO;
import com.example.gadgetrent.Entity.Camara;
import com.example.gadgetrent.Entity.Cliente;
import com.example.gadgetrent.Mapper.ClienteMapper;
import com.example.gadgetrent.Service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service){
        this.service = service;
    }
    @GetMapping("/listar")
    public List<ClienteDTO>listar(){
        return service.listar()
                .stream()
                .map(ClienteMapper :: toDTO)
                .collect(Collectors.toList());
    }
    @PostMapping("/guardar")
    public ClienteDTO guardar(@RequestBody @Valid ClienteDTO dto){

        Cliente clienteGuardado = service.guardar(dto);

        return ClienteMapper.toDTO(clienteGuardado);
    }
    @GetMapping("/buscar/{id}")
    public ClienteDTO buscar(@PathVariable Long id){

        return ClienteMapper.toDTO(service.buscar(id));
    }
    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
    @PutMapping("/actualizar/{id}")
    public ClienteDTO actualizar(@PathVariable Long id, @RequestBody @Valid ClienteDTO dto){

        Cliente actualizar = service.actualizar(id, dto);

        return ClienteMapper.toDTO(actualizar);
    }
}
