package com.example.prueba_java_jr.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data

@Table(name = "Duenos")
public class Dueno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(insertable = true, updatable = false)
    private String nombre;
    @Column(nullable = true)
    private String email;
    @Column(nullable = false)
    private Long telefono;
    @Column(nullable = false)
    private String direccion;

    @OneToMany(mappedBy = "dueno", cascade = CascadeType.ALL, orphanRemoval = true)
    @NotEmpty(message = "El dueño debe tener al menos una mascota")
    private List<Mascota> mascotas;

    public void agregarMascota(Mascota mascota) {
        this.mascotas.add(mascota);
        mascota.setDueno(this);
    }

    public void eliminarMascota(Mascota mascota) {
        this.mascotas.remove(mascota);
        mascota.setDueno(null);
    }

}
