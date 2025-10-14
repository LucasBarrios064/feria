package com.proyecto.feria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.feria.Model.Carrito;

public interface CarritoRepository extends JpaRepository<Carrito, Long> {
    boolean existsByDniCarrito(String dniCarrito);

}