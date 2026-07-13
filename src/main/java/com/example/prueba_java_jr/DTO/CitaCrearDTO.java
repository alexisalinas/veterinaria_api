package com.example.prueba_java_jr.DTO;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CitaCrearDTO {
    @NotNull(message = "La fecha y hora de la cita son obligatorias")
    @Future(message = "La cita debe ser programada en una fecha futura")
    private LocalDateTime fechaHora;

    @NotBlank(message = "El motivo de la cita es obligatorio")
    private String motivo;

    @NotNull(message = "El id del veterinario es obligatorio")
    private Long veterinarioId;

    @NotNull(message = "El id de la mascota es obligatorio")
    private Long mascotaId;
}