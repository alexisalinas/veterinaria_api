package com.example.prueba_java_jr.DTO;

import com.example.prueba_java_jr.Entity.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CitaRespuestaDTO {
    private Long id;
    private LocalDateTime fechaHora;
    private String motivo;
    private Status estatus;

    // Datos del Veterinario
    private Long veterinarioId;
    private String nombreVeterinario;

    // Datos de la Mascota
    private Long mascotaId;
    private String nombreMascota;
}