package com.gpli.backend.controller;

import com.gpli.backend.entity.JourFerie;
import com.gpli.backend.service.JourFerieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jours-feries")
@CrossOrigin(origins = "http://localhost:5173")
public class JourFerieController {

    @Autowired
    private JourFerieService jourFerieService;

    @GetMapping
    public ResponseEntity<List<JourFerie>> getAll() {
        return ResponseEntity.ok(jourFerieService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JourFerie> getById(@PathVariable Long id) {
        return jourFerieService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody JourFerie jourFerie) {
        try {
            JourFerie created = jourFerieService.create(jourFerie);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody JourFerie jourFerie) {
        try {
            JourFerie updated = jourFerieService.update(id, jourFerie);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("non trouvé")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        jourFerieService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
