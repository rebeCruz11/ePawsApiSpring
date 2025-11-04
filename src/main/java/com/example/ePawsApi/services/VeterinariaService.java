package com.example.ePawsApi.services;

import com.example.ePawsApi.models.Veterinaria;
import com.example.ePawsApi.repositories.VeterinariaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VeterinariaService {
    private final VeterinariaRepository veterinariaRepository;

    public List<Veterinaria> obtenerTodas() {
        return veterinariaRepository.findAll();
    }

    public Optional<Veterinaria> obtenerPorId(Integer id) {
        return veterinariaRepository.findById(id);
    }

    public Optional<Veterinaria> obtenerPorUsuario(Integer idUsuario) {
        return veterinariaRepository.findByUsuarioIdUsuario(idUsuario);
    }

    public List<Veterinaria> buscarPorNombre(String nombre) {
        return veterinariaRepository.findByNombreClinicaContaining(nombre);
    }

    public List<Veterinaria> obtenerPorEspecialidad(String especialidad) {
        return veterinariaRepository.findByEspecialidad(especialidad);
    }

    @Transactional
    public Veterinaria crear(Veterinaria veterinaria) {
        return veterinariaRepository.save(veterinaria);
    }

    @Transactional
    public Veterinaria actualizar(Integer id, Veterinaria veterinaria) {
        return veterinariaRepository.findById(id)
                .map(v -> {
                    v.setNombreClinica(veterinaria.getNombreClinica());
                    v.setEspecialidad(veterinaria.getEspecialidad());
                    v.setDireccion(veterinaria.getDireccion());
                    v.setTelefono(veterinaria.getTelefono());
                    return veterinariaRepository.save(v);
                })
                .orElseThrow(() -> new RuntimeException("Veterinaria no encontrada"));
    }

    @Transactional
    public void eliminar(Integer id) {
        veterinariaRepository.deleteById(id);
    }
}