package com.example.prueba_java_jr.Repository;

import com.example.prueba_java_jr.Entity.Cita;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {

    // Trae todas las citas con sus datos asociados
    @Query("SELECT c FROM Cita c LEFT JOIN FETCH c.veterinario LEFT JOIN FETCH c.mascota")
    List<Cita> findAllConRelaciones();

    // Trae una cita específica con sus datos asociados
    @Query("SELECT c FROM Cita c LEFT JOIN FETCH c.veterinario LEFT JOIN FETCH c.mascota WHERE c.id = :id")
    Optional<Cita> findByIdConRelaciones(@Param("id") Long id);

    // El método que usamos en el borrado de mascotas
    boolean existsByMascota_Id(Long mascotaId);
    // Devuelve true si el veterinario ya está ocupado en esa fecha y hora exacta
    boolean existsByVeterinarioIdAndFechaHora(Long veterinarioId, LocalDateTime fechaHora);
}