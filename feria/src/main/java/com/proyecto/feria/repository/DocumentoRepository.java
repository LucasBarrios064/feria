package com.proyecto.feria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.proyecto.feria.Model.Documento;

@Repository
public interface DocumentoRepository extends JpaRepository<Documento, Long> {
}
