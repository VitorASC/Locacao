package com.curso.resources;

import com.curso.domains.dtos.EstudioDTO;
import com.curso.services.EstudioService;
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
@RequestMapping("/api/estudio")
public class EstudioResource {

    private final EstudioService service;

    public EstudioResource(EstudioService service) {
        this.service = service;
    }
    @GetMapping("/all")
    public ResponseEntity<List<EstudioDTO>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }
    @GetMapping
    public ResponseEntity<Page<EstudioDTO>> list(
            @PageableDefault(size = 20, sort = "nomeEstudio") Pageable pageable) {

        List<EstudioDTO> all = service.findAll();
        Page<EstudioDTO> page = new PageImpl<>(all, pageable, all.size());

        return ResponseEntity.ok(page);
    }
    @GetMapping("/{id}")
    public ResponseEntity<EstudioDTO> findById(@PathVariable Integer id) {
        EstudioDTO dto = service.findById(id);
        return ResponseEntity.ok(dto);
    }
    @PostMapping
    public ResponseEntity<EstudioDTO> create(
            @RequestBody @Validated(EstudioDTO.Create.class) EstudioDTO dto) {

        EstudioDTO created = service.create(dto);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }
    @PutMapping("/{id}")
    public ResponseEntity<EstudioDTO> update(
            @PathVariable Integer id,
            @RequestBody @Validated(EstudioDTO.Update.class) EstudioDTO dto) {

        dto.setId(id);
        return ResponseEntity.ok(service.update(id, dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}