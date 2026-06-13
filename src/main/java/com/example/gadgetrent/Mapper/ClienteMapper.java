package com.example.gadgetrent.Mapper;

import com.example.gadgetrent.DTO.ClienteDTO;
import com.example.gadgetrent.Entity.Cliente;

public class ClienteMapper {
    public static ClienteDTO toDTO(Cliente cliente){
        ClienteDTO dto = new ClienteDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setDocumento(cliente.getDocumento());

        return dto;
    }
    public static Cliente toEntity(ClienteDTO dto){
        Cliente cliente = new Cliente();
        cliente.setId(dto.getId());
        cliente.setNombre(dto.getNombre());
        cliente.setDocumento(dto.getDocumento());

        return cliente;
    }
}
