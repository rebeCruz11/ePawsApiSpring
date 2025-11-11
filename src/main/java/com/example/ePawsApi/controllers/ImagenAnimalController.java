package com.example.ePawsApi.controllers;

import com.example.ePawsApi.models.Animal;
import com.example.ePawsApi.models.ImagenAnimal;
import com.example.ePawsApi.repositories.AnimalRepository;
import com.example.ePawsApi.repositories.ImagenAnimalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/imagenes-animales")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ImagenAnimalController {
    private final ImagenAnimalRepository imagenAnimalRepository;
    private final AnimalRepository animalRepository;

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

    // Método POST que acepta el objeto con animal anidado
    @PostMapping
    public ResponseEntity<ImagenAnimal> crear(@RequestBody Map<String, Object> request) {
        try {
            // Extraer el ID del animal del objeto anidado
            Map<String, Object> animalMap = (Map<String, Object>) request.get("animal");
            Integer idAnimal = (Integer) animalMap.get("idAnimal");

            // Buscar el animal
            Animal animal = animalRepository.findById(idAnimal)
                    .orElseThrow(() -> new RuntimeException("Animal no encontrado con ID: " + idAnimal));

            // Crear la imagen
            ImagenAnimal imagen = new ImagenAnimal();
            imagen.setAnimal(animal);
            imagen.setUrl((String) request.get("url"));
            imagen.setNombreArchivo((String) request.get("nombreArchivo"));
            imagen.setMime((String) request.get("mime"));

            ImagenAnimal nuevaImagen = imagenAnimalRepository.save(imagen);
            return ResponseEntity.ok(nuevaImagen);
        } catch (Exception e) {
            System.err.println("Error al crear imagen: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al guardar la imagen: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ImagenAnimal> actualizar(@PathVariable Integer id, @RequestBody ImagenAnimal imagenAnimal) {
        return imagenAnimalRepository.findById(id)
                .map(imagenExistente -> {
                    imagenExistente.setUrl(imagenAnimal.getUrl());
                    imagenExistente.setNombreArchivo(imagenAnimal.getNombreArchivo());
                    imagenExistente.setMime(imagenAnimal.getMime());
                    ImagenAnimal actualizada = imagenAnimalRepository.save(imagenExistente);
                    return ResponseEntity.ok(actualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        return imagenAnimalRepository.findById(id)
                .map(imagen -> {
                    imagenAnimalRepository.delete(imagen);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}