package com.example.ePawsApi.controllers;

import com.example.ePawsApi.models.Animal;
import com.example.ePawsApi.services.AnimalService;
import com.example.ePawsApi.dto.AnimalConImagenesDTO;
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
@RequestMapping("/api/animales")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Validated
public class AnimalController {
    private final AnimalService animalService;

    @GetMapping
    public ResponseEntity<List<Animal>> obtenerTodos() {
        return ResponseEntity.ok(animalService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Animal> obtenerPorId(@PathVariable Integer id) {
        return animalService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/organizacion/{idOrganizacion}")
    public ResponseEntity<List<Animal>> obtenerPorOrganizacion(@PathVariable Integer idOrganizacion) {
        return ResponseEntity.ok(animalService.obtenerPorOrganizacion(idOrganizacion));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Animal>> obtenerPorEstado(@PathVariable Animal.EstadoAnimal estado) {
        return ResponseEntity.ok(animalService.obtenerPorEstado(estado));
    }

    @GetMapping("/especie/{especie}")
    public ResponseEntity<List<Animal>> obtenerPorEspecie(@PathVariable Animal.Especie especie) {
        return ResponseEntity.ok(animalService.obtenerPorEspecie(especie));
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<Animal>> obtenerDisponibles() {
        return ResponseEntity.ok(animalService.obtenerPorEstado(Animal.EstadoAnimal.Disponible));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Animal>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(animalService.buscarPorNombre(nombre));
    }

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Animal animal) {
        try {
            Animal nuevoAnimal = animalService.crear(animal);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoAnimal);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PostMapping("/con-imagenes")
    public ResponseEntity<?> crearConImagenes(@Valid @RequestBody AnimalConImagenesDTO dto) {
        try {
            Animal nuevoAnimal = animalService.crearConImagenes(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoAnimal);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @Valid @RequestBody Animal animal) {
        try {
            Animal actualizado = animalService.actualizar(id, animal);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        animalService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}