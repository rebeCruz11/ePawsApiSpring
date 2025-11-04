package com.example.ePawsApi.controllers;

import com.example.ePawsApi.models.Adopcion;
import com.example.ePawsApi.services.AdopcionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/adopciones")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Validated
public class AdopcionController {
    private final AdopcionService adopcionService;

    @GetMapping
    public ResponseEntity<List<Adopcion>> obtenerTodas() {
        return ResponseEntity.ok(adopcionService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Adopcion> obtenerPorId(@PathVariable Integer id) {
        return adopcionService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<Adopcion>> obtenerPorUsuario(@PathVariable Integer idUsuario) {
        return ResponseEntity.ok(adopcionService.obtenerPorUsuario(idUsuario));
    }

    @GetMapping("/animal/{idAnimal}")
    public ResponseEntity<List<Adopcion>> obtenerPorAnimal(@PathVariable Integer idAnimal) {
        return ResponseEntity.ok(adopcionService.obtenerPorAnimal(idAnimal));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Adopcion>> obtenerPorEstado(@PathVariable Adopcion.EstadoAdopcion estado) {
        return ResponseEntity.ok(adopcionService.obtenerPorEstado(estado));
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Adopcion adopcion) {
        try {
            Adopcion nueva = adopcionService.crear(adopcion);
            return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @Valid @RequestBody Adopcion adopcion) {
        try {
            Adopcion actualizada = adopcionService.actualizar(id, adopcion);
            return ResponseEntity.ok(actualizada);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        adopcionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}