package com.proyecto.feria.controller;

import com.proyecto.feria.Model.Carrito;
import com.proyecto.feria.Model.Feriante;
import com.proyecto.feria.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/mensajes")
public class MensajeController {

    @Autowired
    private FerianteService feriantesService;
    @Autowired
    private CarritoService carritoService;
    @Autowired
    private MensajeService mensajeService;

    @GetMapping
    public String mostrarFormularioMensajes(
            @RequestParam(required = false) String filtro,
            Model model) {

        List<Feriante> feriantes = feriantesService.listarTodos();
        List<Carrito> carritos = carritoService.listarTodos();

        if (filtro != null && !filtro.isEmpty()) {
            feriantes = mensajeService.filtrarFeriantes(feriantes, filtro);
            carritos = mensajeService.filtrarCarritos(carritos, filtro);
        }

        model.addAttribute("feriantes", feriantes);
        model.addAttribute("carritos", carritos);
        model.addAttribute("filtro", filtro);
        return "mensaje_envio";
    }

    @PostMapping("/enviar")
    public String enviarMensajes(
            @RequestParam(required = false) List<Long> feriantesSeleccionados,
            @RequestParam(required = false) List<Long> carritosSeleccionados,
            @RequestParam String mensaje,
            @RequestParam(required = false) boolean enviarEmail,
            @RequestParam(required = false) boolean enviarSms,
            Model model) {

        if ((feriantesSeleccionados == null || feriantesSeleccionados.isEmpty())
                && (carritosSeleccionados == null || carritosSeleccionados.isEmpty())) {
            model.addAttribute("error", "Debe seleccionar al menos un destinatario.");
            return mostrarFormularioMensajes(null, model);
        }

        mensajeService.enviarMensajes(feriantesSeleccionados, carritosSeleccionados, mensaje, enviarEmail, enviarSms);

        model.addAttribute("exito", "Mensajes enviados correctamente.");
        return mostrarFormularioMensajes(null, model);
    }
}
