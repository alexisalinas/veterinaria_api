package com.example.prueba_java_jr.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "Veterinario")
public class Veterinario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "este campo es obligatorio")
    @Column(updatable = false, nullable = false)
    private String nombre;
    @NotBlank(message = "este campo es obligatorio")
    @Column(updatable = false, nullable = false)
    private String especialidad;
    @NotBlank(message = "este campo es obligatorio")
    @Column(updatable = false, nullable = false)
    private String telefono;
    
    @JsonIgnore // 👈 ESTO ROMPE EL CICLO
    @OneToMany (mappedBy = "veterinario", cascade = CascadeType.ALL, orphanRemoval = true)
    List<Cita> citas;
    public void agregarCita(Cita cita) {
        this.citas.add(cita);
        cita.setVeterinario(this);
    }

    public void eliminarCita(Cita cita) {
        this.citas.remove(cita);
        cita.setVeterinario(null);
    }
}
