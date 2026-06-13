package com.example.gadgetrent.Controller;

import com.example.gadgetrent.DTO.LaptopDTO;
import com.example.gadgetrent.Entity.Laptop;
import com.example.gadgetrent.Mapper.LaptopMapper;
import com.example.gadgetrent.Service.LaptopService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/laptops")
public class LaptopController {

    private final LaptopService service;

    public LaptopController(LaptopService service){
        this.service = service;
    }
    @GetMapping("/listar")
    public List<LaptopDTO>listar(){
        return service.listar()
                .stream()
                .map(LaptopMapper :: toDTO)
                .collect(Collectors.toList());
    }
    @PostMapping("/guardar")
    public LaptopDTO guardar(@RequestBody @Valid LaptopDTO dto){

        Laptop laptopGuardado = service.guardar(dto);

        return LaptopMapper.toDTO(laptopGuardado);
    }
    @GetMapping("/buscar/{id}")
    public LaptopDTO buscar(@PathVariable Long id){
        return LaptopMapper.toDTO(service.buscar(id));
    }
    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
    @PutMapping("/actualizar/{id}")
    public LaptopDTO actualizar(@PathVariable Long id, @RequestBody @Valid LaptopDTO dto){

        Laptop actualizar = service.actualizar(id, dto);

        return LaptopMapper.toDTO(actualizar);
    }
}
