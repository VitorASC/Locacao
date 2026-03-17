package com.curso.resources;

import com.curso.domains.dtos.ControleLocacaoDTO;
import com.curso.services.ControleLocacaoService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/controle-locacao")
public class ControleLocacaoResource {

    private final ControleLocacaoService service;

    public ControleLocacaoResource(ControleLocacaoService service) {
        this.service = service;
    }
    @GetMapping
    public ResponseEntity<Page<ControleLocacaoDTO>> list(
            @RequestParam(required = false) Integer clienteId,
            @RequestParam(required = false) Integer filmeId,
            @PageableDefault(size = 20, sort = "observacao") Pageable pageable) {

        Page<ControleLocacaoDTO> page;

        if (clienteId != null && filmeId != null) {
            page = service.findAllByClienteAndFilme(clienteId, filmeId, pageable);
        } else if (clienteId != null) {
            page = service.findAllByCliente(clienteId, pageable);
        } else if (filmeId != null) {
            page = service.findAllByFilme(filmeId, pageable);
        } else {
            page = service.findAll(pageable);
        }

        return ResponseEntity.ok(page);
    }
    @GetMapping("/all")
    public ResponseEntity<List<ControleLocacaoDTO>> listAll(
            @RequestParam(required = false) Integer clienteId,
            @RequestParam(required = false) Integer filmeId) {

        List<ControleLocacaoDTO> body;

        if (clienteId != null && filmeId != null) {
            body = service.findAllByClienteAndFilme(clienteId, filmeId);
        } else if (clienteId != null) {
            body = service.findAllByCliente(clienteId);
        } else if (filmeId != null) {
            body = service.findAllByFilme(filmeId);
        } else {
            body = service.findAll();
        }
        return ResponseEntity.ok(body);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ControleLocacaoDTO> findById(@PathVariable Integer id) {
        ControleLocacaoDTO dto = service.findById(id);
        return ResponseEntity.ok(dto);
    }
    @GetMapping("/observacao/{observacao}")
    public ResponseEntity<ControleLocacaoDTO> findByObservacao(@PathVariable String observacao) {
        ControleLocacaoDTO dto = service.findByObservacao(observacao);
        return ResponseEntity.ok(dto);
    }
}