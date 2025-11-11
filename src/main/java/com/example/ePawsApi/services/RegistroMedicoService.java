package com.example.ePawsApi.services;

import com.example.ePawsApi.models.RegistroMedico;
import com.example.ePawsApi.repositories.RegistroMedicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RegistroMedicoService {
    private final RegistroMedicoRepository registroMedicoRepository;

    public List<RegistroMedico> obtenerTodos() {
        return registroMedicoRepository.findAll();
    }

    public Optional<RegistroMedico> obtenerPorId(Integer id) {
        return registroMedicoRepository.findById(id);
    }

    public List<RegistroMedico> obtenerPorReporte(Integer idReporte) {
        return registroMedicoRepository.findByReporteIdReporte(idReporte);
    }

    public List<RegistroMedico> obtenerPorVeterinaria(Integer idVeterinaria) {
        return registroMedicoRepository.findByVeterinariaIdVeterinaria(idVeterinaria);
    }

    @Transactional
    public RegistroMedico crear(RegistroMedico registro) {
        return registroMedicoRepository.save(registro);
    }

    @Transactional
    public RegistroMedico actualizar(Integer id, RegistroMedico registro) {
        return registroMedicoRepository.findById(id)
                .map(r -> {
                    r.setTipoAtencion(registro.getTipoAtencion());
                    r.setDiagnostico(registro.getDiagnostico());
                    r.setTratamiento(registro.getTratamiento());
                    r.setNotas(registro.getNotas());
                    return registroMedicoRepository.save(r);
                })
                .orElseThrow(() -> new RuntimeException("Registro médico no encontrado"));
    }

    @Transactional
    public void eliminar(Integer id) {
        registroMedicoRepository.deleteById(id);
    }
}