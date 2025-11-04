package com.example.ePawsApi.services;

import com.example.ePawsApi.models.Adopcion;
import com.example.ePawsApi.repositories.AdopcionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdopcionService {
    private final AdopcionRepository adopcionRepository;

    public List<Adopcion> obtenerTodas() {
        return adopcionRepository.findAll();
    }

    public Optional<Adopcion> obtenerPorId(Integer id) {
        return adopcionRepository.findById(id);
    }

    public List<Adopcion> obtenerPorUsuario(Integer idUsuario) {
        return adopcionRepository.findByUsuarioIdUsuario(idUsuario);
    }

    public List<Adopcion> obtenerPorAnimal(Integer idAnimal) {
        return adopcionRepository.findByAnimalIdAnimal(idAnimal);
    }

    public List<Adopcion> obtenerPorEstado(Adopcion.EstadoAdopcion estado) {
        return adopcionRepository.findByEstado(estado);
    }

    @Transactional
    public Adopcion crear(Adopcion adopcion) {
        return adopcionRepository.save(adopcion);
    }

    @Transactional
    public Adopcion actualizar(Integer id, Adopcion adopcion) {
        return adopcionRepository.findById(id)
                .map(a -> {
                    a.setEstado(adopcion.getEstado());
                    a.setComentarios(adopcion.getComentarios());
                    if (adopcion.getProcesadoPor() != null) {
                        a.setProcesadoPor(adopcion.getProcesadoPor());
                        a.setFechaProcesado(LocalDateTime.now());
                    }
                    return adopcionRepository.save(a);
                })
                .orElseThrow(() -> new RuntimeException("Adopción no encontrada"));
    }

    @Transactional
    public void eliminar(Integer id) {
        adopcionRepository.deleteById(id);
    }
}
