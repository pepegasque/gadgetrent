package com.example.gadgetrent.Mapper;

import com.example.gadgetrent.DTO.ReciboDTO;
import com.example.gadgetrent.Entity.Recibo;

public class ReciboMapper {
    public static ReciboDTO toDTO(Recibo recibo){
        ReciboDTO dto = new ReciboDTO();
        dto.setId(recibo.getId());
        dto.setNombre(recibo.getNombre());
        dto.setFecha(recibo.getFecha());

        if(recibo.getCliente() != null){
            dto.setClienteId(recibo.getCliente().getId());
        }

        return dto;
    }
    public static Recibo toEntity(ReciboDTO dto){
        Recibo recibo = new Recibo();
        recibo.setId(dto.getId());
        recibo.setNombre(dto.getNombre());
        recibo.setFecha(dto.getFecha());

        return recibo;
    }
}
