package com.example.prueba_java_jr.DTO;



import lombok.Data;
import java.util.List;

@Data
public class VeterinarioConCitasDTO {
    private Long id;
    private String nombre;
    private String especialidad;

    // En lugar de exponer la entidad Cita completa, usamos un DTO interno plano para la cita
    private List<CitaResumenDTO> citas;
}