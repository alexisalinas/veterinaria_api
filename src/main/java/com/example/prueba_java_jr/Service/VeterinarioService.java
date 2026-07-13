package com.example.prueba_java_jr.Service;

import com.example.prueba_java_jr.DTO.CitaResumenDTO;
import com.example.prueba_java_jr.DTO.VeterinarioConCitasDTO;
import com.example.prueba_java_jr.DTO.VeterinarioRespuestaDTO;
import com.example.prueba_java_jr.Entity.Veterinario;
import com.example.prueba_java_jr.Repository.CitaRepository;
import com.example.prueba_java_jr.Repository.VeterinarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VeterinarioService {

    @Autowired
    private VeterinarioRepository veterinarioRepository;
    @Autowired
    private CitaRepository citaRepository;

    @Transactional(readOnly = true)
    public List<VeterinarioRespuestaDTO> listarVeterinarios() {
        return veterinarioRepository.findAll().stream()
                .map(v -> new VeterinarioRespuestaDTO(v.getId(), v.getNombre(), v.getEspecialidad(), v.getTelefono()))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public VeterinarioRespuestaDTO obtenerVeterinarioPorId(Long id) {
        Veterinario v = veterinarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veterinario no encontrado con id " + id));
        return new VeterinarioRespuestaDTO(v.getId(), v.getNombre(), v.getEspecialidad(), v.getTelefono());
    }

    @Transactional
    public VeterinarioRespuestaDTO actualizarTelefono(Long id, String nuevoTelefono) {
        Veterinario veterinario = veterinarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veterinario no encontrado con id " + id));

        veterinario.setTelefono(nuevoTelefono); // Recuerda quitar updatable = false de la Entidad para este campo
        Veterinario guardado = veterinarioRepository.save(veterinario);

        return new VeterinarioRespuestaDTO(guardado.getId(), guardado.getNombre(), guardado.getEspecialidad(), guardado.getTelefono());
    }

    @Transactional
    public void eliminarVeterinario(Long id) {
        Veterinario v = veterinarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veterinario no encontrado con el id: " + id));

        if (v.getCitas() != null && !v.getCitas().isEmpty()) {
            throw new IllegalStateException("Error: No se puede eliminar al veterinario '" + v.getNombre() +
                    "' porque tiene " + v.getCitas().size() + " cita(s) asignada(s).");
        }

        veterinarioRepository.delete(v);
    }

    @Transactional(readOnly = true)
    public VeterinarioConCitasDTO obtenerVeterinarioConCitas(Long id) {
        // Usamos el método con JOIN FETCH
        Veterinario v = veterinarioRepository.findVeterinarioConCitasById(id)
                .orElseThrow(() -> new RuntimeException("Veterinario no encontrado con el id: " + id));

        if (v.getCitas() == null || v.getCitas().isEmpty()) {
            throw new IllegalArgumentException("El veterinario " + v.getNombre() + " fue encontrado, pero NO tiene citas asignadas.");
        }

        VeterinarioConCitasDTO dto = new VeterinarioConCitasDTO();
        dto.setId(v.getId());
        dto.setNombre(v.getNombre());
        dto.setEspecialidad(v.getEspecialidad());

        List<CitaResumenDTO> citasResumen = v.getCitas().stream()
                .map(cita -> {
                    CitaResumenDTO resumen = new CitaResumenDTO();
                    resumen.setId(cita.getId());
                    resumen.setFechaHora(cita.getFechaHora()); // 👈 Seteamos el LocalDateTime completo
                    resumen.setMotivo(cita.getMotivo());
                    resumen.setEstatus(cita.getEstatus());     // 👈 Seteamos el Enum plano

                    // Extraemos el nombre del paciente de forma segura
                    if (cita.getMascota() != null) {
                        resumen.setNombreMascota(cita.getMascota().getNombre());
                    }
                    return resumen;
                }).collect(Collectors.toList());

        dto.setCitas(citasResumen);
        return dto;
    }
}
