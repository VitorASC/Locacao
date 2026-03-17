package com.curso.services;

import com.curso.domains.Diretor;
import com.curso.domains.dtos.DiretorDTO;
import com.curso.mappers.DiretorMapper;
import com.curso.repositories.DiretorRepository;
import com.curso.repositories.FilmeRepository;
import com.curso.services.exceptions.ObjectNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class DiretorService {

    private final DiretorRepository diretorRepo;
    private final FilmeRepository filmeRepo;

    public DiretorService(DiretorRepository diretorRepo, FilmeRepository filmeRepo) {
        this.diretorRepo = diretorRepo;
        this.filmeRepo = filmeRepo;
    }
    @Transactional(readOnly = true)
    public List<DiretorDTO> findAll() {
        return DiretorMapper.toDtoList(diretorRepo.findAll());
    }
    @Transactional(readOnly = true)
    public DiretorDTO findById(Integer id) {
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id é obrigatório");
        }

        return diretorRepo.findById(id)
                .map(DiretorMapper::toDto)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Diretor não encontrado: id=" + id));
    }
    @Transactional
    public DiretorDTO create(DiretorDTO diretorDTO) {

        if (diretorDTO == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados do diretor são obrigatórios");
        }

        diretorDTO.setId(null);

        Diretor diretor;
        try {
            diretor = DiretorMapper.toEntity(diretorDTO);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
        }

        return DiretorMapper.toDto(diretorRepo.save(diretor));
    }
    @Transactional
    public DiretorDTO update(Integer id, DiretorDTO diretorDTO) {

        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id é obrigatório");
        }

        if (diretorDTO == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados do diretor são obrigatórios");
        }

        Diretor diretor = diretorRepo.findById(id)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Diretor não encontrado: id=" + id));

        DiretorMapper.copyToEntity(diretorDTO, diretor);

        return DiretorMapper.toDto(diretorRepo.save(diretor));
    }
    @Transactional
    public void delete(Integer id) {

        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id é obrigatório");
        }

        Diretor diretor = diretorRepo.findById(id)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Diretor não encontrado: id=" + id));

        if (filmeRepo.existsByDiretor_Id(id)) {
            throw new DataIntegrityViolationException(
                    "Diretor possui filmes associados e não pode ser removido: id=" + id
            );
        }
        diretorRepo.delete(diretor);
    }
}