package com.example.ePawsApi.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "registros_medicos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroMedico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_registro")
    private Integer idRegistro;

    @ManyToOne
    @JoinColumn(name = "id_reporte", nullable = false)
    @NotNull(message = "El reporte es obligatorio")
    private Reporte reporte;

    @ManyToOne
    @JoinColumn(name = "id_veterinaria")
    private Veterinaria veterinaria;

    @Column(name = "fecha_atencion", updatable = false)
    private LocalDateTime fechaAtencion;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_atencion", columnDefinition = "ENUM('Consulta','Tratamiento','Alta','Vacunacion') DEFAULT 'Consulta'")
    @NotNull(message = "El tipo de atención es obligatorio")
    private TipoAtencion tipoAtencion = TipoAtencion.Consulta;

    @Column(columnDefinition = "TEXT")
    @Size(max = 3000, message = "El diagnóstico no puede exceder 3000 caracteres")
    private String diagnostico;

    @Column(columnDefinition = "TEXT")
    @Size(max = 3000, message = "El tratamiento no puede exceder 3000 caracteres")
    private String tratamiento;

    @Column(columnDefinition = "TEXT")
    @Size(max = 2000, message = "Las notas no pueden exceder 2000 caracteres")
    private String notas;

    @PrePersist
    protected void onCreate() {
        fechaAtencion = LocalDateTime.now();
    }

    public enum TipoAtencion { Consulta, Tratamiento, Alta, Vacunacion }
}
