package com.example.ePawsApi.repositories;

import com.example.ePawsApi.models.Veterinaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VeterinariaRepository extends JpaRepository<Veterinaria, Integer> {
    Optional<Veterinaria> findByUsuarioIdUsuario(Integer idUsuario);
    List<Veterinaria> findByNombreClinicaContaining(String nombre);
    List<Veterinaria> findByEspecialidad(String especialidad);
}