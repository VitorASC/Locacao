package com.curso.mappers;

import com.curso.domains.Cliente;
import com.curso.domains.Filme;
import com.curso.domains.ControleLocacao;
import com.curso.domains.enums.Status;
import com.curso.domains.dtos.ControleLocacaoDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class ControleLocacaoMapper {

    private ControleLocacaoMapper() {}

    public static ControleLocacaoDTO toDto(ControleLocacao e) {
        if (e == null) return null;

        Integer idDto = e.getId();
        Integer clienteId = (e.getCliente() == null) ? null : e.getCliente().getId();
        Integer filmeId = (e.getFilme() == null) ? null : e.getFilme().getId();
        int statusInt = e.getStatus().getId();

        return new ControleLocacaoDTO(
                idDto,
                e.getObservacao(),
                clienteId,
                filmeId,
                statusInt
        );
    }
    public static List<ControleLocacaoDTO> toDtoList(Collection<ControleLocacao> entities) {
        if (entities == null) return List.of();

        return entities.stream()
                .filter(Objects::nonNull)
                .map(ControleLocacaoMapper::toDto)
                .collect(Collectors.toList());
    }
    public static Page<ControleLocacaoDTO> toDtoPage(Page<ControleLocacao> page) {
        List<ControleLocacaoDTO> content = toDtoList(page.getContent());
        return new PageImpl<>(content, page.getPageable(), page.getTotalElements());
    }
    public static ControleLocacao toEntity(ControleLocacaoDTO dto, Cliente cliente, Filme filme) {
        if (dto == null) return null;

        ControleLocacao e = new ControleLocacao();

        e.setId(dto.getId());
        e.setObservacao(trim(dto.getComentario()));
        e.setCliente(cliente);
        e.setFilme(filme);
        e.setStatus(Status.toEnum(dto.getStatus()));

        return e;
    }
    public static ControleLocacao toEntity(ControleLocacaoDTO dto,
                                           Function<Integer, Cliente> clienteResolver,
                                           Function<Integer, Filme> filmeResolver) {
        if (dto == null) return null;

        Cliente cliente = (dto.getClienteId() == null) ? null : clienteResolver.apply(dto.getClienteId());
        Filme filme = (dto.getFilmeId() == null) ? null : filmeResolver.apply(dto.getFilmeId());

        return toEntity(dto, cliente, filme);
    }
    public static void copyToEntity(ControleLocacaoDTO dto, ControleLocacao target,
                                    Cliente cliente, Filme filme) {
        if (dto == null || target == null) return;

        target.setObservacao(trim(dto.getComentario()));
        target.setCliente(cliente);
        target.setFilme(filme);
        target.setStatus(Status.toEnum(dto.getStatus()));
    }
    public static void copyToEntity(ControleLocacaoDTO dto,
                                    ControleLocacao target,
                                    Function<Integer, Cliente> clienteResolver,
                                    Function<Integer, Filme> filmeResolver) {
        if (dto == null || target == null) return;

        Cliente cliente = (dto.getClienteId() == null) ? null : clienteResolver.apply(dto.getClienteId());
        Filme filme = (dto.getFilmeId() == null) ? null : filmeResolver.apply(dto.getFilmeId());

        copyToEntity(dto, target, cliente, filme);
    }
    private static String trim(String s) {
        return (s == null) ? null : s.trim();
    }
}