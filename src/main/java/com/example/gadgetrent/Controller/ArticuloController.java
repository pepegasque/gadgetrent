package com.example.gadgetrent.Controller;

import com.example.gadgetrent.DTO.ArticuloDTO;
import com.example.gadgetrent.Entity.Articulo;
import com.example.gadgetrent.Service.ArticuloService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/articulos")
public class ArticuloController {

    private final ArticuloService service;

    public ArticuloController(ArticuloService service){
        this.service = service;
    }
    @GetMapping("/listar")
    public List<Articulo>listar(){
        return service.listar();
    }
    @GetMapping("/buscar/{id}")
    public Articulo buscar(@PathVariable Long id){

        return service.buscar(id);
    }
    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id){

        service.eliminar(id);
    }
    @PutMapping("actualizar/{id}")
    public Articulo actualizar(@PathVariable Long id, @RequestBody @Valid ArticuloDTO dto){

        return service.actualizar(id, dto);
    }

}
