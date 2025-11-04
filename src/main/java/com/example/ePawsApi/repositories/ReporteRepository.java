package com.example.ePawsApi.repositories;

import com.example.ePawsApi.models.Reporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReporteRepository extends JpaRepository<Reporte, Integer> {
    List<Reporte> findByUsuarioIdUsuario(Integer idUsuario);
    List<Reporte> findByVeterinariaIdVeterinaria(Integer idVeterinaria);
    List<Reporte> findByOrganizacionIdOrganizacion(Integer idOrganizacion);
    List<Reporte> findByEstado(Reporte.EstadoReporte estado);
    List<Reporte> findByUbicacionContaining(String ubicacion);
}
