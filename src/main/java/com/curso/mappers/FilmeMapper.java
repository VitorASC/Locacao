package com.curso.mappers;

import com.curso.domains.Diretor;
import com.curso.domains.Estudio;
import com.curso.domains.Filme;
import com.curso.domains.enums.Estado;
import com.curso.domains.dtos.FilmeDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class FilmeMapper {

    private FilmeMapper() {}

    public static FilmeDTO toDto(Filme e) {
        if (e == null) return null;

        Integer idDto = e.getId();
        Integer diretorId = (e.getDiretor() == null) ? null : e.getDiretor().getId();
        Integer estudioId = (e.getEstudio() == null) ? null : e.getEstudio().getId();
        int estadoInt = e.getEstado().getId();

        return new FilmeDTO(
                idDto,
                e.getTitulo(),
                e.getCodigoFilme(),
                e.getDuracaoMinutos(),
                e.getValorCompra(),
                diretorId,
                estudioId,
                estadoInt
        );
    }

    public static List<FilmeDTO> toDtoList(Collection<Filme> entities) {
        if (entities == null) return List.of();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(FilmeMapper::toDto)
                .collect(Collectors.toList());
    }

    public static Page<FilmeDTO> toDtoPage(Page<Filme> page) {
        List<FilmeDTO> content = toDtoList(page.getContent());
        return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
    }

    public static Filme toEntity(FilmeDTO dto, Diretor diretor, Estudio estudio) {
        if (dto == null) return null;

        Filme e = new Filme();

        e.setId(dto.getId());
        e.setTitulo(trim(dto.getTitulo()));
        e.setCodigoFilme(trim(dto.getCodigoFilme()));
        e.setDuracaoMinutos(dto.getDuracaoMinutos());
        e.setValorCompra(dto.getValorCompra());
        e.setDiretor(diretor);
        e.setEstudio(estudio);
        e.setEstado(Estado.toEnum(dto.getEstado()));

        return e;
    }

    public static Filme toEntity(FilmeDTO dto,
                                 Function<Integer, Diretor> diretorResolver,
                                 Function<Integer, Estudio> estudioResolver) {
        if (dto == null) return null;

        Diretor diretor = (dto.getDiretorId() == null) ? null : diretorResolver.apply(dto.getDiretorId());
        Estudio estudio = (dto.getEstudioId() == null) ? null : estudioResolver.apply(dto.getEstudioId());

        return toEntity(dto, diretor, estudio);
    }
    public static void copyToEntity(FilmeDTO dto, Filme target, Diretor diretor, Estudio estudio) {
        if (dto == null || target == null) return;

        target.setTitulo(trim(dto.getTitulo()));
        target.setCodigoFilme(trim(dto.getCodigoFilme()));
        target.setDuracaoMinutos(dto.getDuracaoMinutos());
        target.setValorCompra(dto.getValorCompra());
        target.setDiretor(diretor);
        target.setEstudio(estudio);
        target.setEstado(Estado.toEnum(dto.getEstado()));
    }
    public static void copyToEntity(FilmeDTO dto,
                                    Filme target,
                                    Function<Integer, Diretor> diretorResolver,
                                    Function<Integer, Estudio> estudioResolver) {
        if (dto == null || target == null) return;

        Diretor diretor = (dto.getDiretorId() == null) ? null : diretorResolver.apply(dto.getDiretorId());
        Estudio estudio = (dto.getEstudioId() == null) ? null : estudioResolver.apply(dto.getEstudioId());

        copyToEntity(dto, target, diretor, estudio);
    }
    private static String trim(String s) {
        return (s == null) ? null : s.trim();
    }
}