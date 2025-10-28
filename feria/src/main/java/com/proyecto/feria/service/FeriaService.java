package com.proyecto.feria.service;

import com.proyecto.feria.Model.Feria;
import com.proyecto.feria.Model.Feriante;
import com.proyecto.feria.repository.FeriaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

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

    public List<Feria> obtenerPorRangoFechas(LocalDate desde, LocalDate hasta) {
        return feriaRepo.findByFechaBetween(desde, hasta);
    }

    public List<Map<String, Object>> obtenerRankingFeriantes(List<Feria> ferias) {
        Map<Feriante, Long> contador = new HashMap<>();

        for (Feria feria : ferias) {
            for (Feriante feriante : feria.getFeriantes()) {
                contador.put(feriante, contador.getOrDefault(feriante, 0L) + 1);
            }
        }

        int totalFerias = ferias.size();

        return contador.entrySet().stream()
                .sorted(Map.Entry.<Feriante, Long>comparingByValue().reversed())
                .map(entry -> {
                    Map<String, Object> data = new HashMap<>();
                    data.put("feriante", entry.getKey());
                    data.put("participaciones", entry.getValue());
                    double porcentaje = totalFerias > 0
                            ? (entry.getValue() * 100.0 / totalFerias)
                            : 0;
                    data.put("porcentaje", Math.round(porcentaje * 10.0) / 10.0);
                    return data;
                })
                .collect(Collectors.toList());
    }

    public List<Feria> ultimasFerias() {
        return feriaRepo.findTop3ByOrderByIdDesc();
    }

}
