package com.example.prueba_java_jr.DTO;
import com.example.prueba_java_jr.Entity.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CitaResumenDTO {
    private Long id;
    private LocalDateTime fechaHora; // 👈 Cambiado para coincidir con tu entidad
    private String motivo;
    private Status estatus;         // 👈 Agregado para ver si está ACTIVA, COMPLETADA, etc.
    private String nombreMascota;
}