package com.example.prueba_java_jr.Repository;

import com.example.prueba_java_jr.Entity.Dueno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DuenoRepository extends JpaRepository<Dueno, Long> {
    @Query("SELECT d FROM Dueno d WHERE d.mascotas IS NOT EMPTY")
    List<Dueno> findDuenosConMascotas();
}
