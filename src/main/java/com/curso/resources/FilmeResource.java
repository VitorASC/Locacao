package com.curso.resources;

import com.curso.domains.dtos.FilmeDTO;
import com.curso.services.FilmeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;

@Validated
@RestController
@RequestMapping("/api/filme")
public class FilmeResource {

    private final FilmeService service;

    public FilmeResource(FilmeService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Page<FilmeDTO>> list(
            @RequestParam(required = false) Integer diretorId,
            @RequestParam(required = false) Integer estudioId,
            @PageableDefault(size = 20, sort = "titulo") Pageable pageable) {

        Page<FilmeDTO> page;

        if (diretorId != null && estudioId != null) {
            page = service.findAllByDiretorAndEstudio(diretorId, estudioId, pageable);
        } else if (diretorId != null) {
            page = service.findAllByDiretor(diretorId, pageable);
        } else if (estudioId != null) {
            page = service.findAllByEstudio(estudioId, pageable);
        } else {
            page = service.findAll(pageable);
        }

        return ResponseEntity.ok(page);
    }

    @GetMapping("/all")
    public ResponseEntity<List<FilmeDTO>> listAll(
            @RequestParam(required = false) Integer diretorId,
            @RequestParam(required = false) Integer estudioId) {

        List<FilmeDTO> body;

        if (diretorId != null && estudioId != null) {
            body = service.findAllByDiretorAndEstudio(diretorId, estudioId);
        } else if (diretorId != null) {
            body = service.findAllByDiretor(diretorId);
        } else if (estudioId != null) {
            body = service.findAllByEstudio(estudioId);
        } else {
            body = service.findAll();
        }
        return ResponseEntity.ok(body);
    }
    @GetMapping("/{id}")
    public ResponseEntity<FilmeDTO> findById(@PathVariable Integer id) {
        FilmeDTO dto = service.findById(id);
        return ResponseEntity.ok(dto);
    }
    @GetMapping("/codigo/{codigoFilme}")
    public ResponseEntity<FilmeDTO> findByCodigoFilme(@PathVariable String codigoFilme) {
        FilmeDTO dto = service.findByCodigoFilme(codigoFilme);
        return ResponseEntity.ok(dto);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<FilmeDTO> update(
            @PathVariable Integer id,
            @RequestBody @Validated(FilmeDTO.Update.class) FilmeDTO dto) {

        dto.setId(id);
        return ResponseEntity.ok(service.update(id, dto));
    }
    @PostMapping
    public ResponseEntity<FilmeDTO> create(
            @RequestBody @Validated(FilmeDTO.Create.class) FilmeDTO dto) {

        FilmeDTO created = service.create(dto);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }
}