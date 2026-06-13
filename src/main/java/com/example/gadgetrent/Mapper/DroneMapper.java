package com.example.gadgetrent.Mapper;

import com.example.gadgetrent.DTO.DroneDTO;
import com.example.gadgetrent.Entity.Drone;

public class DroneMapper {
    public static DroneDTO toDTO(Drone drone){
        DroneDTO dto = new DroneDTO();
        dto.setRangoVueloMaximo(drone.getRangoVueloMaximo());

        return dto;
    }
    public static Drone toEntity(DroneDTO dto){
        Drone drone = new Drone();
        drone.setRangoVueloMaximo(dto.getRangoVueloMaximo());

        return drone;
    }
}
