package com.example.ePawsApi.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "reportes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reporte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reporte")
    private Integer idReporte;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;
    
    // Campo temporal para recibir ID desde cliente
    @Transient
    private Integer idUsuario;

    @ManyToOne
    @JoinColumn(name = "id_veterinaria")
    private Veterinaria veterinaria;

    @ManyToOne
    @JoinColumn(name = "id_organizacion")
    private Organizacion organizacion;

    @Column(length = 150)
    @NotBlank(message = "El título es obligatorio")
    @Size(min = 5, max = 150, message = "El título debe tener entre 5 y 150 caracteres")
    private String titulo;

    @Column(columnDefinition = "TEXT")
    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 10, max = 5000, message = "La descripción debe tener entre 10 y 5000 caracteres")
    private String descripcion;

    @Column(length = 150)
    @Size(max = 150, message = "La ubicación no puede exceder 150 caracteres")
    private String ubicacion;

    @Column(name = "foto_url", length = 500)
    @Size(max = 500, message = "La URL de la foto no puede exceder 500 caracteres")
    private String fotoUrl;
    
    @Column(name = "imagen_base64", columnDefinition = "LONGTEXT")
    private String imagenBase64;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('Pendiente','En proceso','Cerrado') DEFAULT 'Pendiente'")
    private EstadoReporte estado = EstadoReporte.Pendiente;

    @Column(name = "fecha_reporte", updatable = false)
    private LocalDateTime fechaReporte;

    @OneToMany(mappedBy = "reporte", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<ImagenReporte> imagenes;

    @OneToMany(mappedBy = "reporte", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<RegistroMedico> registrosMedicos;

    @PrePersist
    protected void onCreate() {
        fechaReporte = LocalDateTime.now();
    }

    public enum EstadoReporte { Pendiente, En_proceso, Cerrado }
}
