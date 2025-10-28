package com.proyecto.feria.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.proyecto.feria.Model.Feria;

public interface FeriaRepository extends JpaRepository<Feria, Long> {
    List<Feria> findByFechaBetween(LocalDate desde, LocalDate hasta);

    List<Feria> findTop3ByOrderByIdDesc();

}
