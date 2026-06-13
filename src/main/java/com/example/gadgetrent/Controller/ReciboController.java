package com.example.gadgetrent.Controller;

import com.example.gadgetrent.DTO.ReciboDTO;
import com.example.gadgetrent.Entity.Recibo;
import com.example.gadgetrent.Mapper.ReciboMapper;
import com.example.gadgetrent.Service.ReciboService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/recibos")
public class ReciboController {

    private final ReciboService service;

    public ReciboController(ReciboService service){
        this.service = service;
    }
    @GetMapping("/listar")
    public List<ReciboDTO>listar(){
        return service.listar()
                .stream()
                .map(ReciboMapper :: toDTO)
                .collect(Collectors.toList());
    }
    @PostMapping("/guardar")
    public ReciboDTO guardar(@RequestBody @Valid ReciboDTO dto){

        Recibo reciboGuardado = service.guardar(dto);

        return ReciboMapper.toDTO(reciboGuardado);
    }
    @GetMapping("/buscar/{id}")
    public ReciboDTO buscar(@PathVariable Long id){
        return ReciboMapper.toDTO(service.buscar(id));
    }
    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
    @PutMapping("/actualizar/{id}")
    public ReciboDTO actualizar(@PathVariable Long id,@RequestBody @Valid ReciboDTO dto){

        Recibo actualizar = service.actualizar(id, dto);

        return ReciboMapper.toDTO(actualizar);
    }
}
