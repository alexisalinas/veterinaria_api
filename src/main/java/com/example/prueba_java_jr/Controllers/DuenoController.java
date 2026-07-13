package com.example.prueba_java_jr.Controllers;

import com.example.prueba_java_jr.DTO.*;
import com.example.prueba_java_jr.Repository.DuenoRepository;
import com.example.prueba_java_jr.Repository.MascotaRepository;
import com.example.prueba_java_jr.Service.DuenoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/duenos")
public class DuenoController {

    @Autowired
    private DuenoRepository duenoRepository;
    @Autowired
    private MascotaRepository mascotaRepository;
    @Autowired
    private DuenoService duenoService;

    @PostMapping("/crear_Dueño")
    public ResponseEntity<DuenoConCantidadDTO> crearDueno(@Valid @RequestBody DuenoCrearDTO duenoDTO) {
        DuenoConCantidadDTO respuesta = duenoService.crearDueno(duenoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping
    public ResponseEntity<List<DuenoConCantidadDTO>> listarDuenos() {
        List<DuenoConCantidadDTO> duenos = duenoService.listarDuenos();
        return ResponseEntity.ok(duenos); // Retorna un HTTP 200 OK con la lista
    }

    //dueños con mascotas
    @GetMapping("/con-mascotas")
    public ResponseEntity<List<DuenoConMascotasDTO>> listarDuenosConMascotas() {
        List<DuenoConMascotasDTO> duenos = duenoService.listarDuenosConMascotas();
        return ResponseEntity.ok(duenos);
    }


    @PutMapping("/actualizar_Dueño/{id}")
    public ResponseEntity<DuenoConCantidadDTO> actualizarDueno(
            @PathVariable Long id,
            @Valid @RequestBody DuenoActualizarDTO duenoActualizarDTO) {

        DuenoConCantidadDTO actualizado = duenoService.actualizarDueno(id, duenoActualizarDTO);
        return ResponseEntity.ok(actualizado);
    }


    @PutMapping("/{id}/mascotas")
    public ResponseEntity<DuenoConMascotasDTO> agregarMascotas(
            @PathVariable Long id,
            @Valid @RequestBody AgregarMascotasRequest request) {

        DuenoConMascotasDTO actualizado = duenoService.agregarMascotas(id, request.getMascotas());
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{duenoId}/mascotas/{mascotaId}")
    public ResponseEntity<String> eliminarMascotaDeDueno(
            @PathVariable Long duenoId,
            @PathVariable Long mascotaId) {

        String mensaje = duenoService.eliminarMascotaDeDueno(duenoId, mascotaId);
        return ResponseEntity.ok(mensaje);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarDueno(@PathVariable Long id) {
        String mensaje = duenoService.eliminarDueno(id);
        return ResponseEntity.ok(mensaje);
    }

    //modifricar mascota por id de dueño y por id de mascota
    @PutMapping("/{duenoId}/mascotas/{mascotaId}")
    public ResponseEntity<MascotaConDuenoDTO> actualizarMascota(
            @PathVariable Long duenoId,
            @PathVariable Long mascotaId,
            @Valid @RequestBody MascotaActualizarDTO dto) {

        MascotaConDuenoDTO actualizada = duenoService.actualizarMascota(duenoId, mascotaId, dto);
        return ResponseEntity.ok(actualizada);
    }


}






