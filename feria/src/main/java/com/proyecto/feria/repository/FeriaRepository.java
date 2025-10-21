package com.proyecto.feria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.proyecto.feria.Model.Feria;

public interface FeriaRepository extends JpaRepository<Feria, Long> {
}
