package com.example.ePawsApi.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDateTime;

@Entity
@Table(name = "imagenes_animales")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImagenAnimal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_imagen_animal")
    private Integer idImagenAnimal;

    @ManyToOne
    @JoinColumn(name = "id_animal", nullable = false)
    @NotNull(message = "El animal es obligatorio")
    @JsonIgnore
    private Animal animal;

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