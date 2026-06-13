package com.example.gadgetrent.Controller;

import com.example.gadgetrent.DTO.LineaDetalleDTO;
import com.example.gadgetrent.Entity.LineaDetalle;
import com.example.gadgetrent.Entity.Recibo;
import com.example.gadgetrent.Mapper.LineaDetalleMapper;
import com.example.gadgetrent.Service.LineaDetalleService;
import com.example.gadgetrent.Service.ReciboService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/lineaDetalles")
public class LineaDetalleController {

    private final LineaDetalleService service;

    public LineaDetalleController(LineaDetalleService service,ReciboService reciboService){
        this.service = service;
    }
    @GetMapping("/listar")
    public List<LineaDetalleDTO>listar(){
        return service.listar()
                .stream()
                .map(LineaDetalleMapper :: toDTO)
                .collect(Collectors.toList());
    }
    @PostMapping("/guardar")
    public LineaDetalleDTO guardar(@RequestBody @Valid LineaDetalleDTO dto){

        LineaDetalle lineaDetalleGuardado = service.guardar(dto);

        return LineaDetalleMapper.toDTO(lineaDetalleGuardado);
    }
    @GetMapping("/buscar/{id}")
    public LineaDetalleDTO buscar(@PathVariable Long id){
        return LineaDetalleMapper.toDTO(service.buscar(id));
    }
    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
    @PutMapping("/actualizar/{id}")
    public LineaDetalleDTO actualizar(@PathVariable Long id, @RequestBody @Valid LineaDetalleDTO dto){

        LineaDetalle actualizar = service.actualizar(id, dto);

        return LineaDetalleMapper.toDTO(actualizar);
    }
}
