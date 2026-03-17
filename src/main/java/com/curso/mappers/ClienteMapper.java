package com.curso.mappers;

import com.curso.domains.Cliente;
import com.curso.domains.dtos.ClienteDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public final class ClienteMapper {

    private ClienteMapper() {}

    public static ClienteDTO toDto(Cliente e) {
        if (e == null) return null;
        return new ClienteDTO(
                e.getId(),
                e.getNome()
        );
    }
    public static Cliente toEntity(ClienteDTO dto) {
        if (dto == null) return null;

        Cliente e = new Cliente();
        e.setId(dto.getId());
        e.setNome(dto.getNome() == null ? null : dto.getNome().trim());

        return e;
    }
    public static void copyToEntity(ClienteDTO dto, Cliente target) {
        if (dto == null || target == null) return;
        target.setNome(dto.getNome() == null ? null : dto.getNome().trim());
    }
    public static List<ClienteDTO> toDtoList(Collection<Cliente> entities) {
        if (entities == null) return List.of();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(ClienteMapper::toDto)
                .collect(Collectors.toList());
    }
    public static List<Cliente> toEntity(Collection<ClienteDTO> dtos) {
        if (dtos == null) return List.of();
        return dtos.stream()
                .filter(Objects::nonNull)
                .map(ClienteMapper::toEntity)
                .collect(Collectors.toList());
    }
    public static Page<ClienteDTO> toDtoPage(Page<Cliente> page) {
        List<ClienteDTO> content = toDtoList(page.getContent());
        return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
    }
}