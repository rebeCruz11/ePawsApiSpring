package com.example.ePawsApi.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "veterinarias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Veterinaria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_veterinaria")
    private Integer idVeterinaria;

    @OneToOne
    @JoinColumn(name = "id_usuario", nullable = false, unique = true)
    @NotNull(message = "El usuario es obligatorio")
    private Usuario usuario;

    @Column(name = "nombre_clinica", nullable = false, length = 150)
    @NotBlank(message = "El nombre de la clínica es obligatorio")
    @Size(min = 3, max = 150, message = "El nombre debe tener entre 3 y 150 caracteres")
    private String nombreClinica;

    @Column(length = 150)
    @Size(max = 150, message = "La especialidad no puede exceder 150 caracteres")
    private String especialidad;

    @Column(length = 150)
    @Size(max = 150, message = "La dirección no puede exceder 150 caracteres")
    private String direccion;

    @Column(length = 30)
    @Pattern(regexp = "^[0-9\\-\\s]*$", message = "El teléfono solo puede contener números, guiones y espacios")
    @Size(max = 30, message = "El teléfono no puede exceder 30 caracteres")
    private String telefono;

    @Column(name = "creado_en", updatable = false)
    private LocalDateTime creadoEn;

    @OneToMany(mappedBy = "veterinaria")
    @JsonIgnore
    private List<Reporte> reportes;

    @OneToMany(mappedBy = "veterinaria")
    @JsonIgnore
    private List<RegistroMedico> registrosMedicos;

    @PrePersist
    protected void onCreate() {
        creadoEn = LocalDateTime.now();
    }
}
