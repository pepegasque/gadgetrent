package com.example.gadgetrent.Mapper;

import com.example.gadgetrent.DTO.LineaDetalleDTO;
import com.example.gadgetrent.Entity.LineaDetalle;

import java.math.BigDecimal;

public class LineaDetalleMapper {
    public static LineaDetalleDTO toDTO(LineaDetalle lineaDetalle){
        LineaDetalleDTO dto = new LineaDetalleDTO();
        dto.setId(lineaDetalle.getId());
        dto.setNombre(lineaDetalle.getNombre());
        dto.setDescripcion(lineaDetalle.getDescripcion());
        dto.setSubTotal(lineaDetalle.getSubTotal());

        if(lineaDetalle.getRecibo() != null){
            dto.setReciboId(lineaDetalle.getRecibo().getId());
        }
        return dto;
    }
    public static LineaDetalle toEntity(LineaDetalleDTO dto){
        LineaDetalle lineaDetalle = new LineaDetalle();
        lineaDetalle.setId(dto.getId());
        lineaDetalle.setNombre(dto.getNombre());
        lineaDetalle.setDescripcion(dto.getDescripcion());
        lineaDetalle.setSubTotal(dto.getSubTotal());

        return lineaDetalle;
    }
}
