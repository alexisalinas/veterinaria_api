package com.example.prueba_java_jr.Controllers;


import com.example.prueba_java_jr.DTO.CitaCrearDTO;
import com.example.prueba_java_jr.DTO.CitaRespuestaDTO;
import com.example.prueba_java_jr.Entity.Status;
import com.example.prueba_java_jr.Service.CitaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @PostMapping
    public ResponseEntity<?> agendarCita(@Valid @RequestBody CitaCrearDTO dto) {
        try {
            CitaRespuestaDTO nuevaCita = citaService.agendarCita(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaCita);
        } catch (IllegalStateException e) {
            // En caso de que el horario ya esté tomado -> 409 Conflict
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (RuntimeException e) {
            // Si no encuentra al veterinario o la mascota -> 400 Bad Request
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<CitaRespuestaDTO>> listarCitas() {
        return ResponseEntity.ok(citaService.listarTodas());
    }

    // Endpoint para cambiar de estado una cita rápidamente (Completarla o Cancelarla)
    @PatchMapping("/{id}/estatus")
    public ResponseEntity<?> cambiarEstatus(@PathVariable Long id, @RequestParam Status nuevoEstatus) {
        try {
            CitaRespuestaDTO modificada = citaService.cambiarEstatus(id, nuevoEstatus);
            return ResponseEntity.ok(modificada);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
