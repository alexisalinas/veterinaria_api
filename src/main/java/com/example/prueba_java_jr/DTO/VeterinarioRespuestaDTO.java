package com.example.prueba_java_jr.DTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VeterinarioRespuestaDTO {
    private Long id;
    private String nombre;
    private String especialidad;
    private String telefono;
}
