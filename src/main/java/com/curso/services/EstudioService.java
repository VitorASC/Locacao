package com.curso.services;

import com.curso.domains.Estudio;
import com.curso.domains.dtos.EstudioDTO;
import com.curso.mappers.EstudioMapper;
import com.curso.repositories.EstudioRepository;
import com.curso.repositories.FilmeRepository;
import com.curso.services.exceptions.ObjectNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EstudioService {

    private final EstudioRepository estudioRepo;
    private final FilmeRepository filmeRepo;

    public EstudioService(EstudioRepository estudioRepo, FilmeRepository filmeRepo) {
        this.estudioRepo = estudioRepo;
        this.filmeRepo = filmeRepo;
    }
    @Transactional(readOnly = true)
    public List<EstudioDTO> findAll() {
        return EstudioMapper.toDtoList(estudioRepo.findAll());
    }
    @Transactional(readOnly = true)
    public EstudioDTO findById(Integer id) {

        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id é obrigatório");
        }

        return estudioRepo.findById(id)
                .map(EstudioMapper::toDto)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Estudio não encontrado: id=" + id));
    }
    @Transactional
    public EstudioDTO create(EstudioDTO estudioDTO) {

        if (estudioDTO == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados do estudio são obrigatórios");
        }

        estudioDTO.setId(null);

        Estudio estudio;
        try {
            estudio = EstudioMapper.toEntity(estudioDTO);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
        }

        return EstudioMapper.toDto(estudioRepo.save(estudio));
    }
    @Transactional
    public EstudioDTO update(Integer id, EstudioDTO estudioDTO) {

        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id é obrigatório");
        }

        if (estudioDTO == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados do estudio são obrigatórios");
        }

        Estudio estudio = estudioRepo.findById(id)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Estudio não encontrado: id=" + id));

        EstudioMapper.copyToEntity(estudioDTO, estudio);

        return EstudioMapper.toDto(estudioRepo.save(estudio));
    }
    @Transactional
    public void delete(Integer id) {

        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id é obrigatório");
        }

        Estudio estudio = estudioRepo.findById(id)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Estudio não encontrado: id=" + id));

        if (filmeRepo.existsByEstudio_Id(id)) {
            throw new DataIntegrityViolationException(
                    "Estudio possui filmes associados e não pode ser removido: id=" + id
            );
        }
        estudioRepo.delete(estudio);
    }
}