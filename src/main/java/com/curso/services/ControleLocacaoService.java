package com.curso.services;

import com.curso.domains.ControleLocacao;
import com.curso.domains.dtos.ControleLocacaoDTO;
import com.curso.mappers.ControleLocacaoMapper;
import com.curso.repositories.ControleLocacaoRepository;
import com.curso.repositories.ClienteRepository;
import com.curso.repositories.FilmeRepository;
import com.curso.services.exceptions.ObjectNotFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ControleLocacaoService {

    private static final int MAX_PAGE_SIZE = 200;

    private final ControleLocacaoRepository controleLocacaoRepo;
    private final ClienteRepository clienteRepo;
    private final FilmeRepository filmeRepo;

    public ControleLocacaoService(ControleLocacaoRepository controleLocacaoRepo,
                                  ClienteRepository clienteRepo,
                                  FilmeRepository filmeRepo) {
        this.controleLocacaoRepo = controleLocacaoRepo;
        this.clienteRepo = clienteRepo;
        this.filmeRepo = filmeRepo;
    }
    @Transactional(readOnly = true)
    public List<ControleLocacaoDTO> findAll() {
        return ControleLocacaoMapper.toDtoList(controleLocacaoRepo.findAll());
    }
    @Transactional(readOnly = true)
    public Page<ControleLocacaoDTO> findAll(Pageable pageable) {

        final Pageable effective = (pageable == null || pageable.isUnpaged())
                ? Pageable.unpaged()
                : PageRequest.of(
                Math.max(0, pageable.getPageNumber()),
                Math.min(pageable.getPageSize(), MAX_PAGE_SIZE),
                pageable.getSort()
        );

        Page<ControleLocacao> page = controleLocacaoRepo.findAll(effective);
        return ControleLocacaoMapper.toDtoPage(page);
    }
    @Transactional(readOnly = true)
    public Page<ControleLocacaoDTO> findAllByCliente(Integer clienteId, Pageable pageable) {

        if (clienteId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "clienteId é obrigatório");
        }

        if (!clienteRepo.existsById(clienteId)) {
            throw new ObjectNotFoundException("Cliente id " + clienteId + " não encontrado");
        }

        final Pageable effective = (pageable == null || pageable.isUnpaged())
                ? Pageable.unpaged()
                : PageRequest.of(
                Math.max(0, pageable.getPageNumber()),
                Math.min(pageable.getPageSize(), MAX_PAGE_SIZE),
                pageable.getSort()
        );

        Page<ControleLocacao> page = controleLocacaoRepo.findByCliente_Id(clienteId, effective);
        return ControleLocacaoMapper.toDtoPage(page);
    }
    public List<ControleLocacaoDTO> findAllByCliente(Integer clienteId) {
        return findAllByCliente(clienteId, Pageable.unpaged()).getContent();
    }
    @Transactional(readOnly = true)
    public Page<ControleLocacaoDTO> findAllByFilme(Integer filmeId, Pageable pageable) {

        if (filmeId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "filmeId é obrigatório");
        }

        if (!filmeRepo.existsById(filmeId)) {
            throw new ObjectNotFoundException("Filme id " + filmeId + " não encontrado");
        }

        final Pageable effective = (pageable == null || pageable.isUnpaged())
                ? Pageable.unpaged()
                : PageRequest.of(
                Math.max(0, pageable.getPageNumber()),
                Math.min(pageable.getPageSize(), MAX_PAGE_SIZE),
                pageable.getSort()
        );

        Page<ControleLocacao> page = controleLocacaoRepo.findByFilme_Id(filmeId, effective);
        return ControleLocacaoMapper.toDtoPage(page);
    }
    public List<ControleLocacaoDTO> findAllByFilme(Integer filmeId) {
        return findAllByFilme(filmeId, Pageable.unpaged()).getContent();
    }
    @Transactional(readOnly = true)
    public Page<ControleLocacaoDTO> findAllByClienteAndFilme(Integer clienteId, Integer filmeId, Pageable pageable) {

        if (!clienteRepo.existsById(clienteId)) {
            throw new ObjectNotFoundException("Cliente id " + clienteId + " não encontrado");
        }

        if (!filmeRepo.existsById(filmeId)) {
            throw new ObjectNotFoundException("Filme id " + filmeId + " não encontrado");
        }

        final Pageable effective = (pageable == null || pageable.isUnpaged())
                ? Pageable.unpaged()
                : PageRequest.of(
                Math.max(0, pageable.getPageNumber()),
                Math.min(pageable.getPageSize(), MAX_PAGE_SIZE),
                pageable.getSort()
        );

        Page<ControleLocacao> page =
                controleLocacaoRepo.findByCliente_IdAndFilme_Id(clienteId, filmeId, effective);

        return ControleLocacaoMapper.toDtoPage(page);
    }
    public List<ControleLocacaoDTO> findAllByClienteAndFilme(Integer clienteId, Integer filmeId) {
        return findAllByClienteAndFilme(clienteId, filmeId, Pageable.unpaged()).getContent();
    }
    @Transactional(readOnly = true)
    public ControleLocacaoDTO findById(Integer id) {

        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id de ControleLocacao é obrigatório");
        }

        return controleLocacaoRepo.findById(id)
                .map(ControleLocacaoMapper::toDto)
                .orElseThrow(() ->
                        new ObjectNotFoundException("ControleLocacao não encontrado: id=" + id));
    }
    @Transactional(readOnly = true)
    public ControleLocacaoDTO findByObservacao(String observacao) {

        if (observacao == null || observacao.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Observação é obrigatória");
        }
        String normalized = observacao.trim();

        return controleLocacaoRepo.findByObservacao(normalized)
                .map(ControleLocacaoMapper::toDto)
                .orElseThrow(() ->
                        new ObjectNotFoundException("ControleLocacao não encontrado: observacao=" + normalized));
    }
}