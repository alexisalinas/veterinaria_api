package com.example.prueba_java_jr.Repository;

import com.example.prueba_java_jr.Entity.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VeterinarioRepository extends JpaRepository<Veterinario,Long> {
    @Query("SELECT v FROM Veterinario v LEFT JOIN FETCH v.citas WHERE v.id = :id")
    Optional<Veterinario> findVeterinarioConCitasById(@Param("id") Long id);
}
