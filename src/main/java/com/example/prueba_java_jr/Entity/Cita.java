package com.example.prueba_java_jr.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Table(name = "Citas")
public class Cita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "fecha_cita", insertable = true, updatable = false)
    private LocalDateTime fechaHora;
    private String motivo;
    @Enumerated(EnumType.STRING)
    private Status estatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Veterinario_id")
    Veterinario veterinario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mascota_id")
    Mascota mascota;



}
