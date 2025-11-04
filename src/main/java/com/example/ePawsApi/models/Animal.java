package com.example.ePawsApi.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "animales")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Animal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_animal")
    private Integer idAnimal;

    @ManyToOne
    @JoinColumn(name = "id_organizacion")
    private Organizacion organizacion;

    @Column(length = 100)
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('Perro','Gato','Otro') DEFAULT 'Perro'")
    @NotNull(message = "La especie es obligatoria")
    private Especie especie = Especie.Perro;

    @Min(value = 0, message = "La edad no puede ser negativa")
    @Max(value = 50, message = "La edad no puede exceder 50")
    private Integer edad;

    @Enumerated(EnumType.STRING)
    @Column(name = "unidad_edad", columnDefinition = "ENUM('Años','Meses') DEFAULT 'Años'")
    private UnidadEdad unidadEdad = UnidadEdad.Años;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('Macho','Hembra','No especificado') DEFAULT 'No especificado'")
    private Sexo sexo = Sexo.No_especificado;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('Disponible','Pendiente','Adoptado','No disponible') DEFAULT 'Disponible'")
    private EstadoAnimal estado = EstadoAnimal.Disponible;

    @Column(columnDefinition = "TEXT")
    @Size(max = 5000, message = "La descripción no puede exceder 5000 caracteres")
    private String descripcion;

    @Column(name = "creado_en", updatable = false)
    private LocalDateTime creadoEn;

    @OneToMany(mappedBy = "animal", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<ImagenAnimal> imagenes;

    @OneToMany(mappedBy = "animal")
    @JsonIgnore
    private List<Adopcion> adopciones;

    @OneToMany(mappedBy = "animal", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<RegistroMedico> registrosMedicos;

    @PrePersist
    protected void onCreate() {
        creadoEn = LocalDateTime.now();
    }

    public enum Especie { Perro, Gato, Otro }
    public enum UnidadEdad { Años, Meses }
    public enum Sexo { Macho, Hembra, No_especificado }
    public enum EstadoAnimal { Disponible, Pendiente, Adoptado, No_disponible }
}