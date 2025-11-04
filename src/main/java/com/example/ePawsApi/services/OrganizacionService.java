package com.example.ePawsApi.services;

import com.example.ePawsApi.models.Organizacion;
import com.example.ePawsApi.repositories.OrganizacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrganizacionService {
    private final OrganizacionRepository organizacionRepository;

    public List<Organizacion> obtenerTodas() {
        return organizacionRepository.findAll();
    }

    public Optional<Organizacion> obtenerPorId(Integer id) {
        return organizacionRepository.findById(id);
    }

    public Optional<Organizacion> obtenerPorUsuario(Integer idUsuario) {
        return organizacionRepository.findByUsuarioIdUsuario(idUsuario);
    }

    public List<Organizacion> buscarPorNombre(String nombre) {
        return organizacionRepository.findByNombreOrganizacionContaining(nombre);
    }

    @Transactional
    public Organizacion crear(Organizacion organizacion) {
        return organizacionRepository.save(organizacion);
    }

    @Transactional
    public Organizacion actualizar(Integer id, Organizacion organizacion) {
        return organizacionRepository.findById(id)
                .map(o -> {
                    o.setNombreOrganizacion(organizacion.getNombreOrganizacion());
                    o.setDescripcion(organizacion.getDescripcion());
                    o.setDireccion(organizacion.getDireccion());
                    o.setTelefono(organizacion.getTelefono());
                    return organizacionRepository.save(o);
                })
                .orElseThrow(() -> new RuntimeException("Organización no encontrada"));
    }

    @Transactional
    public void eliminar(Integer id) {
        organizacionRepository.deleteById(id);
    }
}
