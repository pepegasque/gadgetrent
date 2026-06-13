package com.example.gadgetrent.Service;

import com.example.gadgetrent.DTO.DroneDTO;
import com.example.gadgetrent.Entity.Drone;
import com.example.gadgetrent.Exception.NotFoundException;
import com.example.gadgetrent.Repository.DroneRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Getter
@Setter
public class DroneService {

    private final DroneRepository repository;

    public DroneService(DroneRepository repository){
        this.repository = repository;
    }
    public List<Drone>listar(){
        return repository.findAll();
    }
    public Drone buscar(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));
    }
    public Drone guardar(DroneDTO dto){
        Drone drone = new Drone();

        drone.setRangoVueloMaximo(dto.getRangoVueloMaximo());

        return repository.save(drone);
    }
    public void eliminar(Long id){
        Drone drone = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("eliminar: " + id));
        repository.delete(drone);
    }
    public Drone actualizar(Long id,DroneDTO dto){
        Drone drone = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("No existe: " + id));

        drone.setRangoVueloMaximo(dto.getRangoVueloMaximo());

        return repository.save(drone);
    }
}
