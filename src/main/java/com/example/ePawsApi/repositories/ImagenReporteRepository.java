package com.example.ePawsApi.repositories;

import com.example.ePawsApi.models.ImagenReporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ImagenReporteRepository extends JpaRepository<ImagenReporte, Integer> {
    List<ImagenReporte> findByReporteIdReporte(Integer idReporte);
}