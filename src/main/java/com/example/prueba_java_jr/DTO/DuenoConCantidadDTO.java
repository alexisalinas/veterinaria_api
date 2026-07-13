package com.example.prueba_java_jr.DTO;

import com.example.prueba_java_jr.Entity.Dueno;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({ "id", "nombre", "email", "telefono", "direccion", "cantidadMascotas" })
public class DuenoConCantidadDTO {
    private Long id;
    private String nombre;
    private String email;
    private Long telefono;
    private String direccion;
    private int cantidadMascotas;

    public DuenoConCantidadDTO(Dueno dueno) {
        this.id = dueno.getId();
        this.nombre = dueno.getNombre();
        this.email = dueno.getEmail();
        this.telefono = dueno.getTelefono();
        this.direccion = dueno.getDireccion();
        this.cantidadMascotas = dueno.getMascotas().size();
    }

}
