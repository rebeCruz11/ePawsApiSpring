package com.example.ePawsApi.repositories;

import com.example.ePawsApi.models.Adopcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AdopcionRepository extends JpaRepository<Adopcion, Integer> {
    List<Adopcion> findByUsuarioIdUsuario(Integer idUsuario);
    List<Adopcion> findByAnimalIdAnimal(Integer idAnimal);
    List<Adopcion> findByEstado(Adopcion.EstadoAdopcion estado);
    List<Adopcion> findByProcesadoPorIdUsuario(Integer idUsuario);
}