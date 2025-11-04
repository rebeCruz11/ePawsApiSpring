package com.example.ePawsApi.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "adopciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Adopcion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_adopcion")
    private Integer idAdopcion;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_animal", nullable = false)
    @NotNull(message = "El animal es obligatorio")
    private Animal animal;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('Pendiente','Aprobada','Rechazada','Cancelada') DEFAULT 'Pendiente'")
    private EstadoAdopcion estado = EstadoAdopcion.Pendiente;

    @Column(name = "fecha_solicitud", updatable = false)
    private LocalDateTime fechaSolicitud;

    @Column(name = "fecha_procesado")
    private LocalDateTime fechaProcesado;

    @ManyToOne
    @JoinColumn(name = "procesado_por")
    private Usuario procesadoPor;

    @Column(columnDefinition = "TEXT")
    @Size(max = 2000, message = "Los comentarios no pueden exceder 2000 caracteres")
    private String comentarios;

    @PrePersist
    protected void onCreate() {
        fechaSolicitud = LocalDateTime.now();
    }

    public enum EstadoAdopcion { Pendiente, Aprobada, Rechazada, Cancelada }
}
