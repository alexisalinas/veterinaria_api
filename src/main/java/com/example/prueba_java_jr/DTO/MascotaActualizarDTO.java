package com.example.prueba_java_jr.DTO;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MascotaActualizarDTO {

    @Min(value = 0, message = "La edad no puede ser menor a 0")
    private Long edad;

    @Min(value = 0, message = "El peso no puede ser menor a 0")
    private Double peso;
}
