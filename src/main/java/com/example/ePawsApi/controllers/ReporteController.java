package com.example.ePawsApi.controllers;

import com.example.ePawsApi.models.Reporte;
import com.example.ePawsApi.models.Usuario;
import com.example.ePawsApi.repositories.UsuarioRepository;
import com.example.ePawsApi.services.ReporteService;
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
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Validated
public class ReporteController {
    private final ReporteService reporteService;
    private final UsuarioRepository usuarioRepository;

    @GetMapping
    public ResponseEntity<List<Reporte>> obtenerTodos() {
        return ResponseEntity.ok(reporteService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reporte> obtenerPorId(@PathVariable Integer id) {
        return reporteService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<Reporte>> obtenerPorUsuario(@PathVariable Integer idUsuario) {
        return ResponseEntity.ok(reporteService.obtenerPorUsuario(idUsuario));
    }

    @GetMapping("/veterinaria/{idVeterinaria}")
    public ResponseEntity<List<Reporte>> obtenerPorVeterinaria(@PathVariable Integer idVeterinaria) {
        return ResponseEntity.ok(reporteService.obtenerPorVeterinaria(idVeterinaria));
    }

    @GetMapping("/organizacion/{idOrganizacion}")
    public ResponseEntity<List<Reporte>> obtenerPorOrganizacion(@PathVariable Integer idOrganizacion) {
        return ResponseEntity.ok(reporteService.obtenerPorOrganizacion(idOrganizacion));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Reporte>> obtenerPorEstado(@PathVariable Reporte.EstadoReporte estado) {
        return ResponseEntity.ok(reporteService.obtenerPorEstado(estado));
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Reporte reporte) {
        try {
            // Si viene idUsuario en el JSON, cargar el usuario
            if (reporte.getUsuario() == null && reporte.getIdUsuario() != null) {
                Usuario usuario = usuarioRepository.findById(reporte.getIdUsuario())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + reporte.getIdUsuario()));
                reporte.setUsuario(usuario);
            }
            
            Reporte nuevo = reporteService.crear(reporte);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @Valid @RequestBody Reporte reporte) {
        try {
            Reporte actualizado = reporteService.actualizar(id, reporte);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        reporteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
