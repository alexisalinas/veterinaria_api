package com.example.prueba_java_jr.Service;

import com.example.prueba_java_jr.DTO.*;
import com.example.prueba_java_jr.Entity.Dueno;
import com.example.prueba_java_jr.Entity.Mascota;
import com.example.prueba_java_jr.Repository.DuenoRepository;
import com.example.prueba_java_jr.Repository.MascotaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class DuenoService {
    @Autowired
    private DuenoRepository duenoRepository;
    @Autowired
    private MascotaRepository mascotaRepository;


    @Transactional
    public DuenoConCantidadDTO crearDueno(@Valid DuenoCrearDTO duenoDTO) {
        // 1. Convertir DTO de Dueño a Entidad
        Dueno dueno = new Dueno();
        dueno.setNombre(duenoDTO.getNombre());
        dueno.setEmail(duenoDTO.getEmail());
        dueno.setTelefono(duenoDTO.getTelefono());
        dueno.setDireccion(duenoDTO.getDireccion());

        // 2. Convertir la lista de MascotaCrearDTO a Entidades Mascota
        List<Mascota> mascotas = duenoDTO.getMascotas().stream().map(mDto -> {
            Mascota mascota = new Mascota();
            mascota.setNombre(mDto.getNombre());
            mascota.setEspecie(mDto.getEspecie());
            mascota.setEdad(mDto.getEdad());
            mascota.setPeso(mDto.getPeso());

            // Aquí haces tu lógica: asignas la relación bidireccional
            mascota.setDueno(dueno);
            return mascota;
        }).collect(Collectors.toList());

        // Asignar la lista de mascotas al dueño
        dueno.setMascotas(mascotas);

        // 3. Guardar en la base de datos (guarda dueño y mascotas en cascada)
        Dueno duenoGuardado = duenoRepository.save(dueno);

        // 4. Retornar el DTO de salida que ya tenías armado
        return new DuenoConCantidadDTO(duenoGuardado);
    }
    @Transactional(readOnly = true) // Tip: readOnly optimiza el rendimiento con Hibernate para consultas GET
    public List<DuenoConCantidadDTO> listarDuenos() {
        return duenoRepository.findAll()
                .stream()
                .map(DuenoConCantidadDTO::new)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public List<DuenoConMascotasDTO> listarDuenosConMascotas() {
        return duenoRepository.findDuenosConMascotas()
                .stream()
                .map(DuenoConMascotasDTO::new)
                .collect(Collectors.toList());
    }
    @Transactional
    public DuenoConCantidadDTO actualizarDueno(Long id, @Valid DuenoActualizarDTO dto) {
        return duenoRepository.findById(id).map(dueno -> {
            // Solo actualizamos los campos permitidos que vienen en el DTO
            dueno.setEmail(dto.getEmail());
            dueno.setTelefono(dto.getTelefono());
            dueno.setDireccion(dto.getDireccion());

            // Guardamos los cambios
            Dueno duenoGuardado = duenoRepository.save(dueno);

            // Retornamos el DTO de salida mapeado
            return new DuenoConCantidadDTO(duenoGuardado);
        }).orElseThrow(() -> new RuntimeException("Dueño no encontrado con id " + id));
    }
    @Transactional
    public DuenoConMascotasDTO agregarMascotas(Long id, List<MascotaCrearDTO> nuevasMascotasDTO) {
        return duenoRepository.findById(id).map(dueno -> {

            // Mapeamos los DTOs de entrada a entidades Mascota
            nuevasMascotasDTO.forEach(mDto -> {
                Mascota nuevaMascota = new Mascota();
                nuevaMascota.setNombre(mDto.getNombre());
                nuevaMascota.setEspecie(mDto.getEspecie());
                nuevaMascota.setEdad(mDto.getEdad());
                nuevaMascota.setPeso(mDto.getPeso());

                // Usamos tu método helper de la entidad para mantener la sincronización bidireccional
                dueno.agregarMascota(nuevaMascota);
            });

            // Guardamos el dueño (gracias a CascadeType.ALL, las nuevas mascotas se guardarán automáticamente)
            Dueno duenoActualizado = duenoRepository.save(dueno);

            // Retornamos el DTO de salida con toda la lista de mascotas actualizada
            return new DuenoConMascotasDTO(duenoActualizado);

        }).orElseThrow(() -> new RuntimeException("Dueño no encontrado con id " + id));
    }
    @Transactional
    public String eliminarDueno(Long id) {
        Dueno dueno = duenoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dueño no encontrado con id " + id));

        // Al borrar al dueño, JPA borrará automáticamente las mascotas por el CascadeType.ALL
        duenoRepository.delete(dueno);

        return "Dueño y sus mascotas eliminados correctamente";
    }
    @Transactional
    public String eliminarMascotaDeDueno(Long duenoId, Long mascotaId) {
        Dueno dueno = duenoRepository.findById(duenoId)
                .orElseThrow(() -> new RuntimeException("Dueño no encontrado con id " + duenoId));

        Mascota mascota = mascotaRepository.findById(mascotaId)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada con id " + mascotaId));

        // Validar que la mascota realmente le pertenezca a este dueño antes de hacer nada
        if (!mascota.getDueno().getId().equals(duenoId)) {
            throw new RuntimeException("La mascota con id " + mascotaId + " no pertenece al dueño con id " + duenoId);
        }

        // Eliminamos la mascota del dueño (usa tu método helper)
        dueno.eliminarMascota(mascota);

        if (dueno.getMascotas().isEmpty()) {
            // Si el dueño se quedó sin mascotas, lo borramos por completo
            duenoRepository.delete(dueno);
            return "Se eliminó la mascota y al dueño porque ya no tenía más mascotas registradas.";
        } else {
            // Si aún le quedan mascotas, guardamos el estado del dueño actualizado
            // (Gracias a orphanRemoval = true en la entidad, la mascota eliminada se borrará de la BD)
            duenoRepository.save(dueno);
            return "Mascota eliminada con éxito del dueño con id " + duenoId;
        }
    }
    @Transactional
    public MascotaConDuenoDTO actualizarMascota(Long duenoId, Long mascotaId, @Valid MascotaActualizarDTO dto) {
        // 1. Buscamos la mascota directamente por su ID único
        Mascota mascota = mascotaRepository.findById(mascotaId)
                .orElseThrow(() -> new RuntimeException("No se encontró la mascota con id " + mascotaId));

        // 2. Validación de seguridad: Verificar que esta mascota realmente le pertenezca al dueño de la URL
        if (!mascota.getDueno().getId().equals(duenoId)) {
            throw new RuntimeException("La mascota con id " + mascotaId + " no pertenece al dueño con id " + duenoId);
        }

        // 3. Modificamos solo los campos permitidos del DTO
        mascota.setEdad(dto.getEdad());
        mascota.setPeso(dto.getPeso());

        // 4. Guardamos los cambios
        Mascota mascotaGuardada = mascotaRepository.save(mascota);

        // 5. Convertimos y retornamos tu DTO de salida
        MascotaConDuenoDTO respuesta = new MascotaConDuenoDTO();
        respuesta.setId(mascotaGuardada.getId());
        respuesta.setNombre(mascotaGuardada.getNombre());
        respuesta.setEspecie(mascotaGuardada.getEspecie());
        respuesta.setEdad(mascotaGuardada.getEdad());
        respuesta.setPeso(mascotaGuardada.getPeso());
        respuesta.setDuenoId(mascotaGuardada.getDueno().getId());
        respuesta.setNombreDueno(mascotaGuardada.getDueno().getNombre());

        return respuesta;
    }
}
