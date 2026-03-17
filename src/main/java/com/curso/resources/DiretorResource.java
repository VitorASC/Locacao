package com.curso.resources;

import com.curso.services.DiretorService;
import com.curso.domains.dtos.DiretorDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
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
@RequestMapping("/api/diretor")
public class DiretorResource {

    private final DiretorService service;

    public DiretorResource(DiretorService service) {
        this.service = service;
    }
    @GetMapping("/all")
    public ResponseEntity<List<DiretorDTO>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }
    @GetMapping
    public ResponseEntity<Page<DiretorDTO>> list(
            @PageableDefault(size = 20, sort = "nome") Pageable pageable) {

        List<DiretorDTO> all = service.findAll();
        Page<DiretorDTO> page = new PageImpl<>(all, pageable, all.size());

        return ResponseEntity.ok(page);
    }
    @GetMapping("/{id}")
    public ResponseEntity<DiretorDTO> findById(@PathVariable Integer id) {
        DiretorDTO dto = service.findById(id);
        return ResponseEntity.ok(dto);
    }
    @PostMapping
    public ResponseEntity<DiretorDTO> create(
            @RequestBody @Validated(DiretorDTO.Create.class) DiretorDTO dto) {

        DiretorDTO created = service.create(dto);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }
    @PutMapping("/{id}")
    public ResponseEntity<DiretorDTO> update(
            @PathVariable Integer id,
            @RequestBody @Validated(DiretorDTO.Update.class) DiretorDTO dto) {

        dto.setId(id);
        return ResponseEntity.ok(service.update(id, dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}