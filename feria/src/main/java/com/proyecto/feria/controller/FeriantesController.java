package com.proyecto.feria.controller;

import com.proyecto.feria.Model.Feriante;
import com.proyecto.feria.service.FerianteService;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/feriantes")
public class FeriantesController {

    private final FerianteService ferianteService;

    public FeriantesController(FerianteService ferianteService) {
        this.ferianteService = ferianteService;
    }

    @GetMapping
    public String listarFeriantes(Model model) {
        model.addAttribute("feriantes", ferianteService.listarTodos());
        return "feriante_lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("feriante", new Feriante());
        return "feriante_formulario";
    }

    @PostMapping
    public String guardarFeriantes(@ModelAttribute Feriante feriante, Model model) {
        if (feriante.getId() == null && ferianteService.existePorDni(feriante.getDniFeriante())) {
            model.addAttribute("error", "Ya existe un feriante con ese DNI.");
            model.addAttribute("feriante", feriante);
            return "feriante_formulario";
        }
        ferianteService.guardar(feriante);
        return "redirect:/feriantes";
    }

    @GetMapping("/detalle/{id}")
    public String detalleFeriante(@PathVariable Long id, Model model) {
        Optional<Feriante> feriante = ferianteService.findById(id);
        if (feriante.isPresent()) {
            model.addAttribute("feriante", feriante.get());
        }
        return "feriante_detalle";
    }

    @GetMapping("/editar/{id}")
    public String editarFeriante(@PathVariable Long id, Model model) {
        Optional<Feriante> ferianteOpt = ferianteService.findById(id);

        // Desempaquetar el Optional
        if (ferianteOpt.isPresent()) {
            model.addAttribute("feriante", ferianteOpt.get());
        } else {
            model.addAttribute("feriante", new Feriante());
        }

        return "feriante_formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarFeriantes(@PathVariable Long id) {
        ferianteService.eliminar(id);
        return "redirect:/feriantes";
    }
}
