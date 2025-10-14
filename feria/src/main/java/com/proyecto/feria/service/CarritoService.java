package com.proyecto.feria.service;

import com.proyecto.feria.Model.Carrito;
import com.proyecto.feria.repository.CarritoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CarritoService {

    private final CarritoRepository carritoRepo;

    public CarritoService(CarritoRepository carritoRepo) {
        this.carritoRepo = carritoRepo;
    }

    public List<Carrito> listarTodos() {
        return carritoRepo.findAll();
    }

    public Carrito guardar(Carrito carrito) {
        return carritoRepo.save(carrito);
    }

    public Optional<Carrito> findById(Long id) {
        return carritoRepo.findById(id);
    }

    public List<Carrito> obtenerPorIds(List<Long> ids) {
        return carritoRepo.findAllById(ids);
    }

    public void eliminar(Long id) {
        carritoRepo.deleteById(id);
    }

    public boolean existePorDni(String dni) {
        return carritoRepo.existsByDniCarrito(dni);
    }

    public void actualizar(Carrito carrito) {
        carritoRepo.save(carrito); // Hibernate detecta UPDATE si hay ID
    }

}
