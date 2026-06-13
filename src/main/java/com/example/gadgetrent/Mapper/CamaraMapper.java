package com.example.gadgetrent.Mapper;

import com.example.gadgetrent.DTO.CamaraDTO;
import com.example.gadgetrent.Entity.Camara;

public class CamaraMapper {
    public static CamaraDTO toDTO(Camara camara){
        CamaraDTO dto = new CamaraDTO();
        dto.setMegapixeles(camara.getMegapixeles());

        return dto;
    }
    public static Camara toEntity(CamaraDTO dto){
        Camara camara = new Camara();
        camara.setMegapixeles(dto.getMegapixeles());

        return camara;
    }
}
