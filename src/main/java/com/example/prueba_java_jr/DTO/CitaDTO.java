package com.example.prueba_java_jr.DTO;


import java.time.LocalDateTime;

public record CitaDTO(
        Long id,
        LocalDateTime fechaHora,
        String motivo,
        String estatus,
        String nombreVeterinario,
        String nombreMascota
) {}
