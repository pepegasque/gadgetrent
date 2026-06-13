package com.example.gadgetrent.Mapper;

import com.example.gadgetrent.DTO.LaptopDTO;
import com.example.gadgetrent.Entity.Laptop;

public class LaptopMapper {
    public static LaptopDTO toDTO(Laptop laptop){
        LaptopDTO dto = new LaptopDTO();
        dto.setRam(laptop.getRam());

        return dto;
    }
    public static Laptop toEntity(LaptopDTO dto){
        Laptop laptop = new Laptop();
        laptop.setRam(dto.getRam());

        return laptop;
    }
}
