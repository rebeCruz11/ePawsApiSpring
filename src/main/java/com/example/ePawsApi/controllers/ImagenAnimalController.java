package com.example.ePawsApi.controllers;

import com.example.ePawsApi.models.ImagenAnimal;
import com.example.ePawsApi.repositories.ImagenAnimalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/imagenes-animales")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ImagenAnimalController {
    private final ImagenAnimalRepository imagenAnimalRepository;

    @GetMapping("/animal/{idAnimal}")
    public ResponseEntity<List<ImagenAnimal>> obtenerPorAnimal(@PathVariable Integer idAnimal) {
        return ResponseEntity.ok(imagenAnimalRepository.findByAnimalIdAnimal(idAnimal));
    }

    @GetMapping
    public ResponseEntity<List<ImagenAnimal>> obtenerTodas() {
        return ResponseEntity.ok(imagenAnimalRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ImagenAnimal> obtenerPorId(@PathVariable Integer id) {
        return imagenAnimalRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

