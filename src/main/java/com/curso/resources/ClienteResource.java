package com.curso.resources;

import com.curso.domains.dtos.ClienteDTO;
import com.curso.services.ClienteService;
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
@RequestMapping("/api/cliente")
public class ClienteResource {

    private final ClienteService service;

    public ClienteResource(ClienteService service) {
        this.service = service;
    }
    @GetMapping("/all")
    public ResponseEntity<List<ClienteDTO>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }
    @GetMapping
    public ResponseEntity<Page<ClienteDTO>> list(
            @PageableDefault(size = 20, sort = "nome") Pageable pageable) {

        List<ClienteDTO> all = service.findAll();
        Page<ClienteDTO> page = new PageImpl<>(all, pageable, all.size());

        return ResponseEntity.ok(page);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> findById(@PathVariable Integer id) {
        ClienteDTO dto = service.findById(id);
        return ResponseEntity.ok(dto);
    }
    @PostMapping
    public ResponseEntity<ClienteDTO> create(
            @RequestBody @Validated(ClienteDTO.Create.class) ClienteDTO dto) {

        ClienteDTO created = service.create(dto);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> update(
            @PathVariable Integer id,
            @RequestBody @Validated(ClienteDTO.Update.class) ClienteDTO dto) {

        dto.setId(id);
        return ResponseEntity.ok(service.update(id, dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}