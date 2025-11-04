package com.example.ePawsApi.services;

import com.example.ePawsApi.models.Animal;
import com.example.ePawsApi.models.ImagenAnimal;
import com.example.ePawsApi.models.Organizacion;
import com.example.ePawsApi.repositories.AnimalRepository;
import com.example.ePawsApi.repositories.ImagenAnimalRepository;
import com.example.ePawsApi.repositories.OrganizacionRepository;
import com.example.ePawsApi.dto.AnimalConImagenesDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AnimalService {
    private final AnimalRepository animalRepository;
    private final ImagenAnimalRepository imagenAnimalRepository;
    private final OrganizacionRepository organizacionRepository;

    public List<Animal> obtenerTodos() {
        return animalRepository.findAll();
    }

    public Optional<Animal> obtenerPorId(Integer id) {
        return animalRepository.findById(id);
    }

    public List<Animal> obtenerPorOrganizacion(Integer idOrganizacion) {
        return animalRepository.findByOrganizacionIdOrganizacion(idOrganizacion);
    }

    public List<Animal> obtenerPorEstado(Animal.EstadoAnimal estado) {
        return animalRepository.findByEstado(estado);
    }

    public List<Animal> obtenerPorEspecie(Animal.Especie especie) {
        return animalRepository.findByEspecie(especie);
    }

    public List<Animal> buscarPorNombre(String nombre) {
        return animalRepository.findByNombreContaining(nombre);
    }

    public List<Animal> obtenerDisponiblesPorEspecie(Animal.Especie especie) {
        return animalRepository.findByEstadoAndEspecie(Animal.EstadoAnimal.Disponible, especie);
    }

    @Transactional
    public Animal crear(Animal animal) {
        return animalRepository.save(animal);
    }

    @Transactional
    public Animal crearConImagenes(AnimalConImagenesDTO dto) {
        // Buscar la organización
        Organizacion organizacion = organizacionRepository.findById(dto.getIdOrganizacion())
                .orElseThrow(() -> new RuntimeException("Organización no encontrada"));

        // Crear el animal
        Animal animal = new Animal();
        animal.setOrganizacion(organizacion);
        animal.setNombre(dto.getNombre());
        animal.setEspecie(dto.getEspecie());
        animal.setEdad(dto.getEdad());
        animal.setUnidadEdad(dto.getUnidadEdad() != null ? dto.getUnidadEdad() : Animal.UnidadEdad.Años);
        animal.setSexo(dto.getSexo() != null ? dto.getSexo() : Animal.Sexo.No_especificado);
        animal.setEstado(dto.getEstado() != null ? dto.getEstado() : Animal.EstadoAnimal.Disponible);
        animal.setDescripcion(dto.getDescripcion());

        // Guardar el animal primero
        Animal animalGuardado = animalRepository.save(animal);

        // Guardar las imágenes si existen
        if (dto.getImagenes() != null && !dto.getImagenes().isEmpty()) {
            for (String urlImagen : dto.getImagenes()) {
                ImagenAnimal imagen = new ImagenAnimal();
                imagen.setAnimal(animalGuardado);
                imagen.setUrl(urlImagen);

                // Extraer nombre del archivo de la URL si es posible
                String nombreArchivo = extraerNombreArchivo(urlImagen);
                imagen.setNombreArchivo(nombreArchivo);

                // Intentar determinar el tipo MIME basado en la extensión
                String mime = determinarMimeType(urlImagen);
                imagen.setMime(mime);

                imagenAnimalRepository.save(imagen);
            }
        }

        return animalGuardado;
    }

    private String extraerNombreArchivo(String url) {
        if (url == null || url.isEmpty()) return null;
        try {
            String[] partes = url.split("/");
            return partes[partes.length - 1];
        } catch (Exception e) {
            return null;
        }
    }

    private String determinarMimeType(String url) {
        if (url == null || url.isEmpty()) return null;
        String urlLower = url.toLowerCase();
        if (urlLower.endsWith(".jpg") || urlLower.endsWith(".jpeg")) return "image/jpeg";
        if (urlLower.endsWith(".png")) return "image/png";
        if (urlLower.endsWith(".gif")) return "image/gif";
        if (urlLower.endsWith(".webp")) return "image/webp";
        return "image/jpeg"; // Por defecto
    }

    @Transactional
    public Animal actualizar(Integer id, Animal animal) {
        return animalRepository.findById(id)
                .map(a -> {
                    a.setNombre(animal.getNombre());
                    a.setEspecie(animal.getEspecie());
                    a.setEdad(animal.getEdad());
                    a.setUnidadEdad(animal.getUnidadEdad());
                    a.setSexo(animal.getSexo());
                    a.setEstado(animal.getEstado());
                    a.setDescripcion(animal.getDescripcion());
                    return animalRepository.save(a);
                })
                .orElseThrow(() -> new RuntimeException("Animal no encontrado"));
    }

    @Transactional
    public void eliminar(Integer id) {
        animalRepository.deleteById(id);
    }
}