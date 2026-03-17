package com.curso.mappers;

import com.curso.domains.Estudio;
import com.curso.domains.dtos.EstudioDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public final class EstudioMapper {

    private EstudioMapper() {}

    public static EstudioDTO toDto(Estudio e) {
        if (e == null) return null;

        return new EstudioDTO(
                e.getId(),
                e.getCnpj(),
                e.getNomeEstudio()
        );
    }
    public static Estudio toEntity(EstudioDTO dto) {
        if (dto == null) return null;

        Estudio e = new Estudio();
        e.setId(dto.getId());
        e.setCnpj(dto.getCnpj() == null ? null : dto.getCnpj().trim());
        e.setNomeEstudio(dto.getNomeEstudio() == null ? null : dto.getNomeEstudio().trim());

        return e;
    }
    public static void copyToEntity(EstudioDTO dto, Estudio target) {
        if (dto == null || target == null) return;

        target.setCnpj(dto.getCnpj() == null ? null : dto.getCnpj().trim());
        target.setNomeEstudio(dto.getNomeEstudio() == null ? null : dto.getNomeEstudio().trim());
    }
    public static List<EstudioDTO> toDtoList(Collection<Estudio> entities) {
        if (entities == null) return List.of();

        return entities.stream()
                .filter(Objects::nonNull)
                .map(EstudioMapper::toDto)
                .collect(Collectors.toList());
    }
    public static List<Estudio> toEntity(Collection<EstudioDTO> dtos) {
        if (dtos == null) return List.of();

        return dtos.stream()
                .filter(Objects::nonNull)
                .map(EstudioMapper::toEntity)
                .collect(Collectors.toList());
    }
    public static Page<EstudioDTO> toDtoPage(Page<Estudio> page) {
        List<EstudioDTO> content = toDtoList(page.getContent());
        return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
    }
}