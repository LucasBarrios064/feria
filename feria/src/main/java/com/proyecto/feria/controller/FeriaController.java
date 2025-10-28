package com.proyecto.feria.controller;

import com.proyecto.feria.Model.Feria;
import com.proyecto.feria.service.*;
import com.proyecto.feria.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/ferias")
public class FeriaController {

    private final FeriaService feriaService;
    private final FerianteService ferianteService;
    private final CarritoService carritoService;
    private final FerianteRepository ferianteRepository;
    private final CarritoRepository carritoRepository;

    public FeriaController(FeriaService feriaService, FerianteService ferianteService,
            CarritoService carritoService,
            FerianteRepository ferianteRepository,
            CarritoRepository carritoRepository) {
        this.feriaService = feriaService;
        this.ferianteService = ferianteService;
        this.carritoService = carritoService;
        this.ferianteRepository = ferianteRepository;
        this.carritoRepository = carritoRepository;
    }

    // LISTAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("ferias", feriaService.listarFerias());
        return "feria_lista";
    }

    // FORMULARIO NUEVA FERIA
    @GetMapping("/nueva")
    public String mostrarFormulario(Model model) {
        model.addAttribute("feria", new Feria());
        model.addAttribute("feriantes", ferianteRepository.findAll());
        model.addAttribute("carritos", carritoRepository.findAll());
        model.addAttribute("modo", "crear");
        return "feria_formulario";
    }

    // FORMULARIO EDITAR (usa el mismo HTML)
    @GetMapping("/editar/{id}")
    public String editarFeria(@PathVariable Long id, Model model) {
        Optional<Feria> feriaOpt = feriaService.obtenerPorId(id);
        Feria feria = feriaOpt.orElse(new Feria());
        model.addAttribute("feria", feria);
        model.addAttribute("feriantes", ferianteRepository.findAll());
        model.addAttribute("carritos", carritoRepository.findAll());
        model.addAttribute("modo", "editar");
        return "feria_formulario";
    }

    // GUARDAR / ACTUALIZAR
    @PostMapping("/guardar")
    public String guardarFeria(
            @ModelAttribute Feria feria,
            @RequestParam(required = false) List<Long> ferianteIds,
            @RequestParam(required = false) List<Long> carritoIds,
            @RequestParam Map<String, String> params) {

        // Asociar feriantes y carritos
        if (ferianteIds != null)
            feria.setFeriantes(ferianteService.obtenerPorIds(ferianteIds));

        if (carritoIds != null)
            feria.setCarritos(carritoService.obtenerPorIds(carritoIds));
        feriaService.guardarFeria(feria);
        return "redirect:/ferias";
    }

    @GetMapping("/detalle/{id}")
    public String detalleFeria(@PathVariable Long id, Model model) {
        Optional<Feria> feria = feriaService.obtenerPorId(id);
        feria.ifPresent(value -> model.addAttribute("feria", value));
        return "feria_detalle";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        feriaService.eliminarFeria(id);
        return "redirect:/ferias";
    }

    @GetMapping("/calendario")
    public String verCalendario() {
        return "calendario";
    }

    @GetMapping("/api/eventos")
    @ResponseBody
    public List<Map<String, Object>> obtenerEventos() {
        return feriaService.listarFerias().stream().map(feria -> {
            Map<String, Object> evento = new HashMap<>();
            evento.put("id", feria.getId());
            evento.put("title", feria.getTitulo());
            evento.put("start", feria.getFecha() + "T" + feria.getHoraInicio());
            evento.put("end", feria.getFecha() + "T" + feria.getHoraFin());
            return evento;
        }).collect(Collectors.toList());
    }

}
