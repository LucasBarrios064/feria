package com.proyecto.feria.controller;

import com.proyecto.feria.Model.Carrito;
import com.proyecto.feria.service.CarritoService;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/carritos")
public class CarritosController {

    private final CarritoService carritoService;

    public CarritosController(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    @GetMapping
    public String listarCarritos(Model model) {
        model.addAttribute("carritos", carritoService.listarTodos());
        return "carrito_lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("carrito", new Carrito());
        return "carrito_formulario";
    }

    @PostMapping
    public String guardarCarritos(@ModelAttribute Carrito carrito, Model model) {
        if (carrito.getId() == null && carritoService.existePorDni(carrito.getDniCarrito())) {
            model.addAttribute("error", "Ya existe un carrito con ese DNI.");
            model.addAttribute("carrito", carrito);
            return "carrito_formulario";
        }
        carritoService.guardar(carrito);
        return "redirect:/carritos";
    }

    @GetMapping("/detalle/{id}")
    public String detalleCarrito(@PathVariable Long id, Model model) {
        Optional<Carrito> carrito = carritoService.findById(id);
        if (carrito.isPresent()) {
            model.addAttribute("carrito", carrito.get());
        }
        return "carrito_detalle";
    }

    @GetMapping("/editar/{id}")
    public String editarCarrito(@PathVariable Long id, Model model) {
        Optional<Carrito> carritoOpt = carritoService.findById(id);
        // Desempaquetar el Optional
        if (carritoOpt.isPresent()) {
            model.addAttribute("carrito", carritoOpt.get());
        } else {
            model.addAttribute("carrito", new Carrito());
        }

        return "carrito_formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCarritos(@PathVariable Long id) {
        carritoService.eliminar(id);
        return "redirect:/carritos";
    }
}
