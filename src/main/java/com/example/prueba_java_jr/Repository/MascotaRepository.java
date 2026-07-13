package com.example.prueba_java_jr.Repository;

import com.example.prueba_java_jr.DTO.MascotaConDuenoDTO;
import com.example.prueba_java_jr.Entity.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MascotaRepository extends JpaRepository<Mascota, Long> {
    @Query("SELECT m FROM Mascota m LEFT JOIN FETCH m.dueno")
    List<Mascota> findMascotasConDueno();

    @Query("SELECT m FROM Mascota m LEFT JOIN FETCH m.dueno WHERE m.id = :id")
    Optional<Mascota> findMascotaConDuenoById(@Param("id") Long id);




}
