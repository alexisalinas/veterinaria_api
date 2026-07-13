package com.example.prueba_java_jr.DTO;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class MascotaConDuenoDTO {
    private Long id;
    private String nombre;
    private String especie;
    private Long edad;
    private Double peso;
    private Long duenoId;
    private String nombreDueno;
}
