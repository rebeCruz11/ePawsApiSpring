package com.example.ePawsApi.dto;

import com.example.ePawsApi.models.Animal;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnimalConImagenesDTO {
    @NotNull(message = "El ID de organización es obligatorio")
    private Integer idOrganizacion;

    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    private String nombre;

    @NotNull(message = "La especie es obligatoria")
    private Animal.Especie especie;

    @Min(value = 0, message = "La edad no puede ser negativa")
    @Max(value = 50, message = "La edad no puede exceder 50")
    private Integer edad;

    private Animal.UnidadEdad unidadEdad;

    private Animal.Sexo sexo;

    private Animal.EstadoAnimal estado;

    @Size(max = 5000, message = "La descripción no puede exceder 5000 caracteres")
    private String descripcion;

    // Lista de URLs de imágenes
    private List<String> imagenes;
}

