package com.example.gadgetrent.Controller;

import com.example.gadgetrent.DTO.ArticuloDTO;
import com.example.gadgetrent.DTO.CamaraDTO;
import com.example.gadgetrent.Entity.Camara;
import com.example.gadgetrent.Mapper.CamaraMapper;
import com.example.gadgetrent.Service.CamaraService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/camaras")
public class CamaraController {

    private final CamaraService service;

    public CamaraController(CamaraService service){
        this.service = service;
    }
    @GetMapping("/listar")
    public List<CamaraDTO>listar(){
        return service.listar()
                .stream()
                .map(CamaraMapper :: toDTO)
                .collect(Collectors.toList());
    }
    @PostMapping("/guardar")
    public CamaraDTO guardar(@RequestBody @Valid CamaraDTO dto){

        Camara camaraGuardado = service.guardar(dto);

        return CamaraMapper.toDTO(camaraGuardado);
    }
    @GetMapping("/buscar/{id}")
    public CamaraDTO buscar(@PathVariable Long id){

        return CamaraMapper.toDTO(service.buscar(id));
    }
    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id){

        service.eliminar(id);
    }
    @PutMapping("/actualizar/{id}")
    public CamaraDTO actualizar(@PathVariable Long id, @RequestBody @Valid CamaraDTO dto){

        Camara actualizar = service.actualizar(id, dto);

        return CamaraMapper.toDTO(actualizar);
    }
}
