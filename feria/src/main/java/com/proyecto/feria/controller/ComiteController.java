package com.proyecto.feria.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.proyecto.feria.Model.Feriante;
import com.proyecto.feria.repository.FerianteRepository;
import com.proyecto.feria.service.FerianteService;

@Controller
@RequestMapping("/comite")
public class ComiteController {

    @Autowired
    private FerianteRepository ferianteRepository;

    @Autowired
    private FerianteService ferianteService;

    @GetMapping
    public String verComite(
            @RequestParam(required = false) String buscar,
            Model model) {

        // Consultar según el filtro
        List<Feriante> feriantes = ferianteService.buscarPorFiltro(buscar);

        // Separar comité de no comité
        List<Feriante> feriantesComite = feriantes.stream()
                .filter(Feriante::getComite)
                .collect(Collectors.toList());

        List<Feriante> otrosFeriantes = feriantes.stream()
                .filter(f -> !f.getComite())
                .collect(Collectors.toList());

        // Pasar a la vista
        model.addAttribute("feriantesComite", feriantesComite);
        model.addAttribute("otrosFeriantes", otrosFeriantes);
        model.addAttribute("buscar", buscar);

        return "comite";
    }

    @GetMapping("/agregar/{id}")
    public String agregarAlComite(@PathVariable Long id) {
        Feriante feriante = ferianteRepository.findById(id).orElse(null);
        if (feriante != null) {
            feriante.setComite(true);
            ferianteRepository.save(feriante);
        }
        return "redirect:/comite";
    }

    @GetMapping("/quitar/{id}")
    public String quitarDelComite(@PathVariable Long id) {
        Feriante feriante = ferianteRepository.findById(id).orElse(null);
        if (feriante != null) {
            feriante.setComite(false);
            ferianteRepository.save(feriante);
        }
        return "redirect:/comite";
    }
}
