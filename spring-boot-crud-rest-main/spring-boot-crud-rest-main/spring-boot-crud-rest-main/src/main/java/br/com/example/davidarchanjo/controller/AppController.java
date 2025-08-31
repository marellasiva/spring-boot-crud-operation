package br.com.example.davidarchanjo.controller;

import br.com.example.davidarchanjo.model.dto.AppDTO;
import br.com.example.davidarchanjo.service.AppService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/apps")
public class AppController {

    private final AppService service;

    // Manual constructor for injection (no Lombok)
    public AppController(AppService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody AppDTO dto, UriComponentsBuilder uriBuilder) {
        Long appId = service.createNewApp(dto);
        UriComponents uriComponents = uriBuilder.path("/api/v1/apps/{id}").buildAndExpand(appId);
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(uriComponents.toUri());
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Optional<AppDTO>>> getAll() {
        List<Optional<AppDTO>> apps = service.getAllApps();
        return ResponseEntity.ok(apps);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppDTO> getById(@PathVariable Long id) {
        Optional<AppDTO> dtoOptional = service.getAppById(id);
        return dtoOptional.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @Valid @RequestBody AppDTO dto) {
        Optional<AppDTO> updated = service.updateApp(id, dto);
        return updated.map(a -> ResponseEntity.noContent().<Void>build())
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteAppById(id);
        return ResponseEntity.ok().build();
    }
}
