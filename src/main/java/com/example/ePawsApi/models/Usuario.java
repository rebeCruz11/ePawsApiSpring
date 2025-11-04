package com.example.ePawsApi.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer idUsuario;

    @ManyToOne
    @JoinColumn(name = "id_rol", nullable = false)
    @NotNull(message = "El rol es obligatorio")
    private Rol rol;

    @Column(nullable = false, length = 100)
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Column(length = 100)
    @Size(max = 100, message = "El apellido no puede exceder 100 caracteres")
    private String apellido;

    @Column(nullable = false, unique = true, length = 150)
    @NotBlank(message = "El correo es obligatorio")
    @Size(max = 150, message = "El correo no puede exceder 150 caracteres")
    private String correo;

    // ✅ CAMBIA ESTO:
    @Column(nullable = false)
    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 5, message = "La contraseña debe tener al menos 5 caracteres")
    private String contrasena;

    @Column(length = 30)
    @Size(max = 30, message = "El teléfono no puede exceder 30 caracteres")
    private String telefono;

    @Column(length = 150)
    @Size(max = 150, message = "La dirección no puede exceder 150 caracteres")
    private String direccion;

    @Column(name = "creado_en", updatable = false)
    private LocalDateTime creadoEn;

    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    @JsonIgnore
    private Organizacion organizacion;

    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    @JsonIgnore
    private Veterinaria veterinaria;

    @PrePersist
    protected void onCreate() {
        creadoEn = LocalDateTime.now();
    }
}