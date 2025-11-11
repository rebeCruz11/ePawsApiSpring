package com.example.ePawsApi.repositories;

import com.example.ePawsApi.models.RegistroMedico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RegistroMedicoRepository extends JpaRepository<RegistroMedico, Integer> {
    List<RegistroMedico> findByReporteIdReporte(Integer idReporte);
    List<RegistroMedico> findByVeterinariaIdVeterinaria(Integer idVeterinaria);
    List<RegistroMedico> findByTipoAtencion(RegistroMedico.TipoAtencion tipoAtencion);
}
