package ru.fa.miniregister.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.fa.miniregister.domain.RecordEntity;
import ru.fa.miniregister.service.RecordService;

import java.net.URI;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/records")
public class RecordRestController {

    private final RecordService service;

    public RecordRestController(RecordService service) {
        this.service = service;
    }

    @GetMapping
    public List<RecordEntity> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public RecordEntity get(@PathVariable long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<RecordEntity> create(@Valid @RequestBody RecordEntity record) {
        RecordEntity created = service.create(record);
        // 201 Created + Location: /api/records/{id}
        return ResponseEntity
                .created(URI.create("/api/records/" + created.getId()))
                .body(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> notFound(NoSuchElementException e) {
        // 404 Not Found
        return ResponseEntity.status(404).body(e.getMessage());
    }
}
