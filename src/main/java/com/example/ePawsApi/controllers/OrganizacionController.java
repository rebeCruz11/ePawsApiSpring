package com.example.ePawsApi.controllers;

import com.example.ePawsApi.models.Organizacion;
import com.example.ePawsApi.services.OrganizacionService;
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
@RequestMapping("/api/organizaciones")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Validated
public class OrganizacionController {
    private final OrganizacionService organizacionService;

    @GetMapping
    public ResponseEntity<List<Organizacion>> obtenerTodas() {
        return ResponseEntity.ok(organizacionService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Organizacion> obtenerPorId(@PathVariable Integer id) {
        return organizacionService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<Organizacion> obtenerPorUsuario(@PathVariable Integer idUsuario) {
        return organizacionService.obtenerPorUsuario(idUsuario)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Organizacion>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(organizacionService.buscarPorNombre(nombre));
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Organizacion organizacion) {
        try {
            Organizacion nueva = organizacionService.crear(organizacion);
            return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @Valid @RequestBody Organizacion organizacion) {
        try {
            Organizacion actualizada = organizacionService.actualizar(id, organizacion);
            return ResponseEntity.ok(actualizada);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        organizacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}