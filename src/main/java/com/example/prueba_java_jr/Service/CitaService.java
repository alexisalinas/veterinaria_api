package com.example.prueba_java_jr.Service;

import com.example.prueba_java_jr.DTO.CitaCrearDTO;
import com.example.prueba_java_jr.DTO.CitaRespuestaDTO;
import com.example.prueba_java_jr.Entity.Cita;
import com.example.prueba_java_jr.Entity.Mascota;
import com.example.prueba_java_jr.Entity.Status;
import com.example.prueba_java_jr.Entity.Veterinario;
import com.example.prueba_java_jr.Repository.CitaRepository;
import com.example.prueba_java_jr.Repository.MascotaRepository;
import com.example.prueba_java_jr.Repository.VeterinarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private VeterinarioRepository veterinarioRepository;

    @Autowired
    private MascotaRepository mascotaRepository;

    @Transactional
    public CitaRespuestaDTO agendarCita(CitaCrearDTO dto) {
        // 1. Validamos si el veterinario ya tiene otra cita en ese mismo horario
        boolean estaOcupado = citaRepository.existsByVeterinarioIdAndFechaHora(
                dto.getVeterinarioId(), dto.getFechaHora());

        if (estaOcupado) {
            throw new IllegalStateException("El veterinario ya tiene una cita programada para la fecha y hora seleccionada.");
        }

        // 2. Si está libre, buscamos las entidades de forma normal
        Veterinario vet = veterinarioRepository.findById(dto.getVeterinarioId())
                .orElseThrow(() -> new RuntimeException("Veterinario no encontrado con id " + dto.getVeterinarioId()));

        Mascota mascota = mascotaRepository.findById(dto.getMascotaId())
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada con id " + dto.getMascotaId()));

        Cita cita = Cita.builder()
                .fechaHora(dto.getFechaHora())
                .motivo(dto.getMotivo())
                .estatus(Status.PROGRAMADA)
                .veterinario(vet)
                .mascota(mascota)
                .build();

        Cita guardada = citaRepository.save(cita);
        return mapearADto(guardada);
    }

    @Transactional(readOnly = true)
    public List<CitaRespuestaDTO> listarTodas() {
        return citaRepository.findAllConRelaciones().stream()
                .map(this::mapearADto)
                .collect(Collectors.toList());
    }

    @Transactional
    public CitaRespuestaDTO cambiarEstatus(Long id, Status nuevoEstatus) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con id " + id));

        cita.setEstatus(nuevoEstatus);
        return mapearADto(citaRepository.save(cita));
    }

    // Método privado auxiliar para no repetir código de mapeo
    private CitaRespuestaDTO mapearADto(Cita cita) {
        CitaRespuestaDTO dto = new CitaRespuestaDTO();
        dto.setId(cita.getId());
        dto.setFechaHora(cita.getFechaHora());
        dto.setMotivo(cita.getMotivo());
        dto.setEstatus(cita.getEstatus());

        if (cita.getVeterinario() != null) {
            dto.setVeterinarioId(cita.getVeterinario().getId());
            dto.setNombreVeterinario(cita.getVeterinario().getNombre());
        }

        if (cita.getMascota() != null) {
            dto.setMascotaId(cita.getMascota().getId());
            dto.setNombreMascota(cita.getMascota().getNombre());
        }
        return dto;
    }
}
