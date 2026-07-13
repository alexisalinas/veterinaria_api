package com.example.prueba_java_jr.DTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DuenoCrearDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Email(message = "El formato del email no es válido")
    private String email; // Lo dejamos opcional u obligatorio según tu regla, pero si viene, se valida el formato

    @NotNull(message = "El teléfono es obligatorio")
    private Long telefono;

    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;

    @NotEmpty(message = "El dueño debe tener al menos una mascota")
    @Valid // ¡ESTA ANOTACIÓN ES CLAVE! Obliga a Spring a validar cada mascota dentro de la lista
    private List<MascotaCrearDTO> mascotas;
}
