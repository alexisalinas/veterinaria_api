package com.example.prueba_java_jr.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

// Creamos un DTO rápido para envolver la petición
@Data
public class AgregarMascotasRequest {
    @NotEmpty(message = "La lista de mascotas no puede estar vacía")
    @Valid
    private List<MascotaCrearDTO> mascotas;
}