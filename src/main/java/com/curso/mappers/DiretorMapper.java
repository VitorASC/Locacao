package com.curso.mappers;

import com.curso.domains.Diretor;
import com.curso.domains.dtos.DiretorDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public final class DiretorMapper {

    private DiretorMapper() {}

    public static DiretorDTO toDto(Diretor e) {
        if (e == null) return null;

        return new DiretorDTO(
                e.getId(),
                e.getNome(),
                e.getDocumento()
        );
    }
    public static Diretor toEntity(DiretorDTO dto) {
        if (dto == null) return null;

        Diretor e = new Diretor();
        e.setId(dto.getId());
        e.setNome(dto.getNome() == null ? null : dto.getNome().trim());
        e.setDocumento(dto.getDocumento() == null ? null : dto.getDocumento().trim());

        return e;
    }
    public static void copyToEntity(DiretorDTO dto, Diretor target) {
        if (dto == null || target == null) return;

        target.setNome(dto.getNome() == null ? null : dto.getNome().trim());
        target.setDocumento(dto.getDocumento() == null ? null : dto.getDocumento().trim());
    }
    public static List<DiretorDTO> toDtoList(Collection<Diretor> entities) {
        if (entities == null) return List.of();

        return entities.stream()
                .filter(Objects::nonNull)
                .map(DiretorMapper::toDto)
                .collect(Collectors.toList());
    }
    public static List<Diretor> toEntity(Collection<DiretorDTO> dtos) {
        if (dtos == null) return List.of();

        return dtos.stream()
                .filter(Objects::nonNull)
                .map(DiretorMapper::toEntity)
                .collect(Collectors.toList());
    }
    public static Page<DiretorDTO> toDtoPage(Page<Diretor> page) {
        List<DiretorDTO> content = toDtoList(page.getContent());
        return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
    }
}