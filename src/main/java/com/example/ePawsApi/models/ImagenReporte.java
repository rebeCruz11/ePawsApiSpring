package com.example.ePawsApi.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDateTime;

@Entity
@Table(name = "imagenes_reportes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImagenReporte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_imagen_reporte")
    private Integer idImagenReporte;

    @ManyToOne
    @JoinColumn(name = "id_reporte", nullable = false)
    @NotNull(message = "El reporte es obligatorio")
    @JsonIgnore
    private Reporte reporte;

    @Column(nullable = false, length = 1024)
    @NotBlank(message = "La URL es obligatoria")
    @Size(max = 1024, message = "La URL no puede exceder 1024 caracteres")
    private String url;

    @Column(name = "nombre_archivo", length = 255)
    @Size(max = 255, message = "El nombre del archivo no puede exceder 255 caracteres")
    private String nombreArchivo;

    @Column(length = 100)
    @Size(max = 100, message = "El tipo MIME no puede exceder 100 caracteres")
    private String mime;

    @Column(name = "subido_en", updatable = false)
    private LocalDateTime subidoEn;

    @PrePersist
    protected void onCreate() {
        subidoEn = LocalDateTime.now();
    }
}
