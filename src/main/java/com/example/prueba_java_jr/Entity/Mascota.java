package com.example.prueba_java_jr.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "Mascotas")
public class Mascota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(updatable = false, nullable = false)
    private String nombre;
    @Column(updatable = false, nullable = false)
    private String especie;
    @Column(nullable = true)
    private Long edad;
    @Column(nullable = true)
    private Double peso;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "Dueno_id")
    @JsonIgnore
    Dueno dueno;
}
