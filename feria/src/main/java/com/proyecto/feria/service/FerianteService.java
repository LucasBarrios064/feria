package com.proyecto.feria.service;

import com.proyecto.feria.Model.Feriante;
import com.proyecto.feria.repository.FerianteRepository;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FerianteService {

    private final FerianteRepository ferianteRepo;

    public FerianteService(FerianteRepository ferianteRepo) {
        this.ferianteRepo = ferianteRepo;
    }

    public List<Feriante> listarTodos() {
        return ferianteRepo.findAll();
    }

    public Feriante guardar(Feriante feriante) {
        return ferianteRepo.save(feriante);
    }

    public Optional<Feriante> findById(Long id) {
        return ferianteRepo.findById(id);
    }

    public List<Feriante> obtenerPorIds(List<Long> ids) {
        return ferianteRepo.findAllById(ids);
    }

    public void eliminar(Long id) {
        ferianteRepo.deleteById(id);
    }

    public boolean existePorDni(String dni) {
        return ferianteRepo.existsByDniFeriante(dni);
    }

    public void actualizar(Feriante feriante) {
        ferianteRepo.save(feriante); // Hibernate detecta UPDATE si hay ID
    }

    public List<Feriante> getFeriantesDelComite() {
        return ferianteRepo.findByComiteTrue();
    }

    public List<Feriante> getFeriantesFueraDelComite() {
        return ferianteRepo.findByComiteFalse();
    }

    public void agregarAlComite(Long id) {
        Feriante f = ferianteRepo.findById(id).orElseThrow();
        f.setComite(true);
        ferianteRepo.save(f);
    }

    public void quitarDelComite(Long id) {
        Feriante f = ferianteRepo.findById(id).orElseThrow();
        f.setComite(false);
        ferianteRepo.save(f);
    }

    public List<Feriante> buscarPorFiltro(String filtro) {
        if (filtro == null || filtro.isEmpty()) {
            return ferianteRepo.findAll();
        }
        return ferianteRepo.buscarPorFiltro(filtro);
    }
}
