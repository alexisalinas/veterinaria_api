package com.example.prueba_java_jr.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DuenoActualizarDTO {

    @Email(message = "El formato del email no es válido")
    private String email;

    @NotNull(message = "El teléfono es obligatorio")
    private Long telefono;

    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;
}
