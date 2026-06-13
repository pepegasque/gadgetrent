package com.example.gadgetrent.Controller;

import com.example.gadgetrent.DTO.DroneDTO;
import com.example.gadgetrent.Entity.Drone;
import com.example.gadgetrent.Mapper.DroneMapper;
import com.example.gadgetrent.Service.DroneService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/drones")
public class DroneController {

    private final DroneService service;

    public DroneController(DroneService service){
        this.service = service;
    }
    @GetMapping("/listar")
    public List<DroneDTO>listar(){
        return service.listar()
                .stream()
                .map(DroneMapper :: toDTO)
                .collect(Collectors.toList());
    }
    @PostMapping("/guardar")
    public DroneDTO guardar(@RequestBody @Valid DroneDTO dto){

        Drone droneGuardado = service.guardar(dto);

        return DroneMapper.toDTO(droneGuardado);
    }
    @GetMapping("/buscar/{id}")
    public DroneDTO buscar(@PathVariable Long id){
        return DroneMapper.toDTO(service.buscar(id));
    }
    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
    @PutMapping("/actualizar/{id}")
    public DroneDTO actualizar(@PathVariable Long id, @RequestBody @Valid DroneDTO dto){

        Drone actualizar = service.actualizar(id, dto);

        return DroneMapper.toDTO(actualizar);
    }
}
