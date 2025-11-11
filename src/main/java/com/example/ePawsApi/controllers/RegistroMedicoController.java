package com.example.ePawsApi.controllers;

import com.example.ePawsApi.models.RegistroMedico;
import com.example.ePawsApi.services.RegistroMedicoService;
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
@RequestMapping("/api/registros-medicos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Validated
public class RegistroMedicoController {
    private final RegistroMedicoService registroMedicoService;

    @GetMapping
    public ResponseEntity<List<RegistroMedico>> obtenerTodos() {
        return ResponseEntity.ok(registroMedicoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistroMedico> obtenerPorId(@PathVariable Integer id) {
        return registroMedicoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/reporte/{idReporte}")
    public ResponseEntity<List<RegistroMedico>> obtenerPorReporte(@PathVariable Integer idReporte) {
        return ResponseEntity.ok(registroMedicoService.obtenerPorReporte(idReporte));
    }

    @GetMapping("/veterinaria/{idVeterinaria}")
    public ResponseEntity<List<RegistroMedico>> obtenerPorVeterinaria(@PathVariable Integer idVeterinaria) {
        return ResponseEntity.ok(registroMedicoService.obtenerPorVeterinaria(idVeterinaria));
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody RegistroMedico registro) {
        try {
            RegistroMedico nuevo = registroMedicoService.crear(registro);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @Valid @RequestBody RegistroMedico registro) {
        try {
            RegistroMedico actualizado = registroMedicoService.actualizar(id, registro);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        registroMedicoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
