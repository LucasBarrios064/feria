package com.proyecto.feria.service;

import com.proyecto.feria.Model.Feria;
import com.proyecto.feria.repository.FeriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FeriaService {
    private final FeriaRepository feriaRepo;

    public FeriaService(FeriaRepository feriaRepo) {
        this.feriaRepo = feriaRepo;
    }

    public List<Feria> listarFerias() {
        return feriaRepo.findAll();
    }

    public void guardarFeria(Feria feria) {
        feriaRepo.save(feria);
    }

    public Optional<Feria> obtenerPorId(Long id) {
        return feriaRepo.findById(id);
    }

    public void eliminarFeria(Long id) {
        feriaRepo.deleteById(id);
    }
}
