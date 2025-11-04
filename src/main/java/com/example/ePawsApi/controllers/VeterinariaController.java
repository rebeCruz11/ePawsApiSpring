package com.example.ePawsApi.controllers;

import com.example.ePawsApi.models.Veterinaria;
import com.example.ePawsApi.services.VeterinariaService;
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
@RequestMapping("/api/veterinarias")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Validated
public class VeterinariaController {
    private final VeterinariaService veterinariaService;

    @GetMapping
    public ResponseEntity<List<Veterinaria>> obtenerTodas() {
        return ResponseEntity.ok(veterinariaService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Veterinaria> obtenerPorId(@PathVariable Integer id) {
        return veterinariaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<Veterinaria> obtenerPorUsuario(@PathVariable Integer idUsuario) {
        return veterinariaService.obtenerPorUsuario(idUsuario)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Veterinaria>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(veterinariaService.buscarPorNombre(nombre));
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Veterinaria veterinaria) {
        try {
            Veterinaria nueva = veterinariaService.crear(veterinaria);
            return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @Valid @RequestBody Veterinaria veterinaria) {
        try {
            Veterinaria actualizada = veterinariaService.actualizar(id, veterinaria);
            return ResponseEntity.ok(actualizada);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        veterinariaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
