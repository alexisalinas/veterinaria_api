package com.example.prueba_java_jr.Service;

import com.example.prueba_java_jr.DTO.MascotaConDuenoDTO;
import com.example.prueba_java_jr.Entity.Mascota;
import com.example.prueba_java_jr.Repository.CitaRepository;
import com.example.prueba_java_jr.Repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class mascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;
    @Autowired
    private CitaRepository citaRepository;

    @Transactional(readOnly = true)
    public List<MascotaConDuenoDTO> listarMascotasConDueno() {
        return mascotaRepository.findMascotasConDueno()
                .stream()
                .map(mascota -> {
                    MascotaConDuenoDTO dto = new MascotaConDuenoDTO();

                    // Mapeamos los datos propios de la mascota
                    dto.setId(mascota.getId());
                    dto.setNombre(mascota.getNombre());
                    dto.setEspecie(mascota.getEspecie());
                    dto.setEdad(mascota.getEdad());
                    dto.setPeso(mascota.getPeso());

                    // Validamos al dueño de forma segura antes de usar sus métodos
                    if (mascota.getDueno() != null) {
                        dto.setDuenoId(mascota.getDueno().getId());
                        dto.setNombreDueno(mascota.getDueno().getNombre());
                    }

                    return dto;
                })
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public MascotaConDuenoDTO obtenerMascotaConDueno(Long id) {
        Mascota mascota = mascotaRepository.findMascotaConDuenoById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada con id " + id));

        // Mapeamos manualmente al DTO plano de forma segura
        MascotaConDuenoDTO dto = new MascotaConDuenoDTO();
        dto.setId(mascota.getId());
        dto.setNombre(mascota.getNombre());
        dto.setEspecie(mascota.getEspecie());
        dto.setEdad(mascota.getEdad());
        dto.setPeso(mascota.getPeso());

        if (mascota.getDueno() != null) {
            dto.setDuenoId(mascota.getDueno().getId());
            dto.setNombreDueno(mascota.getDueno().getNombre());
        }

        return dto;
    }

    @Transactional
    public void eliminarMascota(Long id) {
        Mascota mascota = mascotaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada con id " + id));

        boolean tieneCitas = citaRepository.existsByMascota_Id(id);

        if (tieneCitas) {
            // Lanzamos una excepción personalizada o genérica que el controlador pueda atrapar
            throw new IllegalStateException("No se puede eliminar la mascota porque tiene citas registradas");
        }

        mascotaRepository.delete(mascota);
    }
}
