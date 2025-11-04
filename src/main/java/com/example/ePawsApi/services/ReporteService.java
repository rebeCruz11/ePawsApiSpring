package com.example.ePawsApi.services;

import com.example.ePawsApi.models.Reporte;
import com.example.ePawsApi.repositories.ReporteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReporteService {
    private final ReporteRepository reporteRepository;

    public List<Reporte> obtenerTodos() {
        return reporteRepository.findAll();
    }

    public Optional<Reporte> obtenerPorId(Integer id) {
        return reporteRepository.findById(id);
    }

    public List<Reporte> obtenerPorUsuario(Integer idUsuario) {
        return reporteRepository.findByUsuarioIdUsuario(idUsuario);
    }

    public List<Reporte> obtenerPorVeterinaria(Integer idVeterinaria) {
        return reporteRepository.findByVeterinariaIdVeterinaria(idVeterinaria);
    }

    public List<Reporte> obtenerPorOrganizacion(Integer idOrganizacion) {
        return reporteRepository.findByOrganizacionIdOrganizacion(idOrganizacion);
    }

    public List<Reporte> obtenerPorEstado(Reporte.EstadoReporte estado) {
        return reporteRepository.findByEstado(estado);
    }

    @Transactional
    public Reporte crear(Reporte reporte) {
        return reporteRepository.save(reporte);
    }

    @Transactional
    public Reporte actualizar(Integer id, Reporte reporte) {
        return reporteRepository.findById(id)
                .map(r -> {
                    r.setTitulo(reporte.getTitulo());
                    r.setDescripcion(reporte.getDescripcion());
                    r.setUbicacion(reporte.getUbicacion());
                    r.setFotoUrl(reporte.getFotoUrl());
                    r.setEstado(reporte.getEstado());
                    r.setVeterinaria(reporte.getVeterinaria());
                    r.setOrganizacion(reporte.getOrganizacion());
                    return reporteRepository.save(r);
                })
                .orElseThrow(() -> new RuntimeException("Reporte no encontrado"));
    }

    @Transactional
    public void eliminar(Integer id) {
        reporteRepository.deleteById(id);
    }
}
