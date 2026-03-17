package com.curso.services;

import com.curso.domains.Diretor;
import com.curso.domains.Estudio;
import com.curso.domains.Filme;
import com.curso.domains.dtos.FilmeDTO;
import com.curso.mappers.FilmeMapper;
import com.curso.repositories.ControleLocacaoRepository;
import com.curso.repositories.FilmeRepository;
import com.curso.repositories.DiretorRepository;
import com.curso.repositories.EstudioRepository;
import com.curso.services.exceptions.ObjectNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FilmeService {

    private static final int MAX_PAGE_SIZE = 200;

    private final FilmeRepository filmeRepo;
    private final DiretorRepository diretorRepo;
    private final EstudioRepository estudioRepo;
    private final ControleLocacaoRepository controleLocacaoRepo;

    public FilmeService(FilmeRepository filmeRepo,
                        DiretorRepository diretorRepo,
                        EstudioRepository estudioRepo,
                        ControleLocacaoRepository controleLocacaoRepo) {
        this.filmeRepo = filmeRepo;
        this.diretorRepo = diretorRepo;
        this.estudioRepo = estudioRepo;
        this.controleLocacaoRepo = controleLocacaoRepo;
    }

    @Transactional(readOnly = true)
    public List<FilmeDTO> findAll() {
        return FilmeMapper.toDtoList(filmeRepo.findAll());
    }
    @Transactional(readOnly = true)
    public Page<FilmeDTO> findAll(Pageable pageable) {

        Pageable effective = (pageable == null || pageable.isUnpaged())
                ? Pageable.unpaged()
                : PageRequest.of(
                Math.max(0, pageable.getPageNumber()),
                Math.min(pageable.getPageSize(), MAX_PAGE_SIZE),
                pageable.getSort()
        );

        Page<Filme> page = filmeRepo.findAll(effective);
        return FilmeMapper.toDtoPage(page);
    }
    @Transactional(readOnly = true)
    public Page<FilmeDTO> findAllByDiretor(Integer diretorId, Pageable pageable) {

        if (diretorId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "diretorId é obrigatório");
        }

        if (!diretorRepo.existsById(diretorId)) {
            throw new ObjectNotFoundException("Diretor id " + diretorId + " não encontrado");
        }

        Pageable effective = (pageable == null || pageable.isUnpaged())
                ? Pageable.unpaged()
                : PageRequest.of(
                Math.max(0, pageable.getPageNumber()),
                Math.min(pageable.getPageSize(), MAX_PAGE_SIZE),
                pageable.getSort()
        );

        Page<Filme> page = filmeRepo.findByDiretor_Id(diretorId, effective);
        return FilmeMapper.toDtoPage(page);
    }

    public List<FilmeDTO> findAllByDiretor(Integer diretorId) {
        return findAllByDiretor(diretorId, Pageable.unpaged()).getContent();
    }
    @Transactional(readOnly = true)
    public Page<FilmeDTO> findAllByEstudio(Integer estudioId, Pageable pageable) {

        if (estudioId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "estudioId é obrigatório");
        }

        if (!estudioRepo.existsById(estudioId)) {
            throw new ObjectNotFoundException("Estudio id " + estudioId + " não encontrado");
        }

        Pageable effective = (pageable == null || pageable.isUnpaged())
                ? Pageable.unpaged()
                : PageRequest.of(
                Math.max(0, pageable.getPageNumber()),
                Math.min(pageable.getPageSize(), MAX_PAGE_SIZE),
                pageable.getSort()
        );

        Page<Filme> page = filmeRepo.findByEstudio_Id(estudioId, effective);
        return FilmeMapper.toDtoPage(page);
    }

    public List<FilmeDTO> findAllByEstudio(Integer estudioId) {
        return findAllByEstudio(estudioId, Pageable.unpaged()).getContent();
    }
    @Transactional(readOnly = true)
    public Page<FilmeDTO> findAllByDiretorAndEstudio(Integer diretorId, Integer estudioId, Pageable pageable) {

        if (!diretorRepo.existsById(diretorId)) {
            throw new ObjectNotFoundException("Diretor id " + diretorId + " não encontrado");
        }

        if (!estudioRepo.existsById(estudioId)) {
            throw new ObjectNotFoundException("Estudio id " + estudioId + " não encontrado");
        }

        Pageable effective = (pageable == null || pageable.isUnpaged())
                ? Pageable.unpaged()
                : PageRequest.of(
                Math.max(0, pageable.getPageNumber()),
                Math.min(pageable.getPageSize(), MAX_PAGE_SIZE),
                pageable.getSort()
        );

        Page<Filme> page =
                filmeRepo.findByDiretor_IdAndEstudio_Id(diretorId, estudioId, effective);

        return FilmeMapper.toDtoPage(page);
    }

    public List<FilmeDTO> findAllByDiretorAndEstudio(Integer diretorId, Integer estudioId) {
        return findAllByDiretorAndEstudio(diretorId, estudioId, Pageable.unpaged()).getContent();
    }
    @Transactional(readOnly = true)
    public FilmeDTO findById(Integer id) {

        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id de Filme é obrigatório");
        }

        return filmeRepo.findById(id)
                .map(FilmeMapper::toDto)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Filme não encontrado: id=" + id));
    }
    @Transactional(readOnly = true)
    public FilmeDTO findByCodigoFilme(String codigoFilme) {

        if (codigoFilme == null || codigoFilme.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Código do filme é obrigatório");
        }

        String normalized = codigoFilme.trim();

        return filmeRepo.findByCodigoFilme(normalized)
                .map(FilmeMapper::toDto)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Filme não encontrado: código=" + normalized));
    }
    @Transactional
    public FilmeDTO create(FilmeDTO dto) {

        if (dto == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados do filme são obrigatórios");
        }

        Integer diretorId = dto.getDiretorId();
        Integer estudioId = dto.getEstudioId();

        if (diretorId == null || estudioId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Diretor e Estudio são obrigatórios");
        }

        Diretor diretor = diretorRepo.findById(diretorId)
                .orElseThrow(() -> new ObjectNotFoundException("Diretor não encontrado: id=" + diretorId));

        Estudio estudio = estudioRepo.findById(estudioId)
                .orElseThrow(() -> new ObjectNotFoundException("Estudio não encontrado: id=" + estudioId));

        dto.setId(null);

        Filme filme = FilmeMapper.toEntity(dto, diretor, estudio);

        return FilmeMapper.toDto(filmeRepo.save(filme));
    }
    @Transactional
    public FilmeDTO update(Integer id, FilmeDTO dto) {

        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id é obrigatório");
        }

        if (dto == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados do filme são obrigatórios");
        }

        Filme filme = filmeRepo.findById(id)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Filme não encontrado: id=" + id));

        Integer diretorId = dto.getDiretorId();
        Integer estudioId = dto.getEstudioId();

        Diretor diretor = diretorRepo.findById(diretorId)
                .orElseThrow(() -> new ObjectNotFoundException("Diretor não encontrado: id=" + diretorId));

        Estudio estudio = estudioRepo.findById(estudioId)
                .orElseThrow(() -> new ObjectNotFoundException("Estudio não encontrado: id=" + estudioId));

        FilmeMapper.copyToEntity(dto, filme, diretor, estudio);

        return FilmeMapper.toDto(filmeRepo.save(filme));
    }
    @Transactional
    public void delete(Integer id) {

        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id é obrigatório");
        }

        Filme filme = filmeRepo.findById(id)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Filme não encontrado: id=" + id));

        if (controleLocacaoRepo.existsByFilme_Id(id)) {
            throw new DataIntegrityViolationException(
                    "Filme possui locações associadas e não pode ser removido: id=" + id
            );
        }
        filmeRepo.delete(filme);
    }
}