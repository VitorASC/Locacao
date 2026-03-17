package com.curso.services;

import com.curso.domains.Cliente;
import com.curso.domains.dtos.ClienteDTO;
import com.curso.mappers.ClienteMapper;
import com.curso.repositories.ClienteRepository;
import com.curso.repositories.ControleLocacaoRepository;
import com.curso.services.exceptions.ObjectNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepo;
    private final ControleLocacaoRepository controleLocacaoRepo;

    public ClienteService(ClienteRepository clienteRepo,
                          ControleLocacaoRepository controleLocacaoRepo) {
        this.clienteRepo = clienteRepo;
        this.controleLocacaoRepo = controleLocacaoRepo;
    }
    @Transactional(readOnly = true)
    public List<ClienteDTO> findAll() {
        return ClienteMapper.toDtoList(clienteRepo.findAll());
    }
    @Transactional(readOnly = true)
    public ClienteDTO findById(Integer id) {

        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id é obrigatório");
        }

        return clienteRepo.findById(id)
                .map(ClienteMapper::toDto)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Cliente não encontrado: id=" + id));
    }
    @Transactional
    public ClienteDTO create(ClienteDTO clienteDTO) {

        if (clienteDTO == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados do cliente são obrigatórios");
        }

        clienteDTO.setId(null);

        Cliente cliente;
        try {
            cliente = ClienteMapper.toEntity(clienteDTO);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
        }

        return ClienteMapper.toDto(clienteRepo.save(cliente));
    }
    @Transactional
    public ClienteDTO update(Integer id, ClienteDTO clienteDTO) {

        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id é obrigatório");
        }

        if (clienteDTO == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados do cliente são obrigatórios");
        }

        Cliente cliente = clienteRepo.findById(id)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Cliente não encontrado: id=" + id));

        ClienteMapper.copyToEntity(clienteDTO, cliente);

        return ClienteMapper.toDto(clienteRepo.save(cliente));
    }
    @Transactional
    public void delete(Integer id) {

        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id é obrigatório");
        }

        Cliente cliente = clienteRepo.findById(id)
                .orElseThrow(() ->
                        new ObjectNotFoundException("Cliente não encontrado: id=" + id));

        if (controleLocacaoRepo.existsByCliente_Id(id)) {
            throw new DataIntegrityViolationException(
                    "Cliente possui filmes associados e não pode ser removido: id=" + id
            );
        }
        clienteRepo.delete(cliente);
    }
}