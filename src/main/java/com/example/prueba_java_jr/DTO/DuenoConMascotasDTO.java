package com.example.prueba_java_jr.DTO;

import com.example.prueba_java_jr.Entity.Dueno;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
public class DuenoConMascotasDTO {
    private Long id;
    private String nombre;
    private String email;
    private Long telefono;
    private String direccion;
    private List<MascotaResumenDTO> mascotas;

    public DuenoConMascotasDTO(Dueno dueno) {
        this.id = dueno.getId();
        this.nombre = dueno.getNombre();
        this.email = dueno.getEmail();
        this.telefono = dueno.getTelefono();
        this.direccion = dueno.getDireccion();

        // Mapeamos las entidades Mascota al DTO plano libre de recursión
        this.mascotas = dueno.getMascotas().stream()
                .map(m -> new MascotaResumenDTO(m.getId(), m.getNombre(), m.getEspecie(), m.getEdad(), m.getPeso()))
                .collect(Collectors.toList());
    }
}