package com.example.prueba_java_jr.Controllers;


import com.example.prueba_java_jr.DTO.MascotaConDuenoDTO;
import com.example.prueba_java_jr.Entity.Mascota;
import com.example.prueba_java_jr.Repository.CitaRepository;
import com.example.prueba_java_jr.Repository.MascotaRepository;
import com.example.prueba_java_jr.Service.mascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@RestController
@RequestMapping("api/mascotas")
public class MascotaController {

    @Autowired
    private MascotaRepository mascotaRepository;
    @Autowired
    mascotaService mascotaService;

    @Autowired
    private CitaRepository citaRepository;

    //Listar todas las mascotas (con nombre del dueño)
    @GetMapping("/con-dueno")
    public ResponseEntity<List<MascotaConDuenoDTO>> listarMascotasConDueno() {
        //  SOLUCIÓN: Usa 'mascotaService' en minúscula
        List<MascotaConDuenoDTO> lista = mascotaService.listarMascotasConDueno();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}/con-dueno")
    public ResponseEntity<MascotaConDuenoDTO> obtenerMascotaConDueno(@PathVariable Long id) {
        MascotaConDuenoDTO dto = mascotaService.obtenerMascotaConDueno(id);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarMascota(@PathVariable Long id) {
        try {
            mascotaService.eliminarMascota(id);
            return ResponseEntity.ok("Mascota eliminada correctamente");
        } catch (IllegalStateException e) {
            // 1. Primero atrapamos el caso específico (Conflicto de citas) -> 409
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (RuntimeException e) {
            // 2. Después atrapamos el caso general (No encontrado / id no existe) -> 404
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

}




