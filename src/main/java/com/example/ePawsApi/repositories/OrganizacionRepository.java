package com.example.ePawsApi.repositories;

import com.example.ePawsApi.models.Organizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrganizacionRepository extends JpaRepository<Organizacion, Integer> {
    Optional<Organizacion> findByUsuarioIdUsuario(Integer idUsuario);
    List<Organizacion> findByNombreOrganizacionContaining(String nombre);
}
