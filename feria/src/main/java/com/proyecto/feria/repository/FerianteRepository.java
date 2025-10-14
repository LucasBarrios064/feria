package com.proyecto.feria.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.proyecto.feria.Model.Feriante;

public interface FerianteRepository extends JpaRepository<Feriante, Long> {
    boolean existsByDniFeriante(String dniFeriante);

    List<Feriante> findByComiteTrue();

    List<Feriante> findByComiteFalse();

    // Busca por DNI, nombre o apellido ignorando mayúsculas/minúsculas
    @Query("SELECT f FROM Feriante f " +
            "WHERE LOWER(f.dniFeriante) LIKE LOWER(CONCAT('%', :filtro, '%')) " +
            "   OR LOWER(f.nombreFeriante) LIKE LOWER(CONCAT('%', :filtro, '%')) " +
            "   OR LOWER(f.apellidoFeriante) LIKE LOWER(CONCAT('%', :filtro, '%'))")
    List<Feriante> buscarPorFiltro(@Param("filtro") String filtro);
}
