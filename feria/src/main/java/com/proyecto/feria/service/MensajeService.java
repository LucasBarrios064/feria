package com.proyecto.feria.service;

import com.proyecto.feria.Model.Carrito;
import com.proyecto.feria.Model.Feriante;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MensajeService {

    @Autowired
    private FerianteService feriantesService;
    @Autowired
    private CarritoService carritoService;
    @Autowired
    private EmailService emailService;
    @Autowired
    private TwilioService twilioService;

    // Filtros de búsqueda
    public List<Feriante> filtrarFeriantes(List<Feriante> feriantes, String filtro) {
        String f = filtro.toLowerCase();
        return feriantes.stream()
                .filter(x -> (x.getNombreFeriante() != null && x.getNombreFeriante().toLowerCase().contains(f)) ||
                        (x.getApellidoFeriante() != null && x.getApellidoFeriante().toLowerCase().contains(f)) ||
                        (x.getDniFeriante() != null && x.getDniFeriante().toLowerCase().contains(f)))
                .collect(Collectors.toList());
    }

    public List<Carrito> filtrarCarritos(List<Carrito> carritos, String filtro) {
        String f = filtro.toLowerCase();
        return carritos.stream()
                .filter(x -> (x.getNombreCarrito() != null && x.getNombreCarrito().toLowerCase().contains(f)) ||
                        (x.getApellidoCarrito() != null && x.getApellidoCarrito().toLowerCase().contains(f)) ||
                        (x.getDniCarrito() != null && x.getDniCarrito().toLowerCase().contains(f)))
                .collect(Collectors.toList());
    }

    // Envío de mensajes
    public void enviarMensajes(List<Long> idsFeriantes, List<Long> idsCarritos,
            String mensaje, boolean enviarEmail, boolean enviarSms) {

        if (enviarEmail) {
            if (idsFeriantes != null)
                feriantesService.obtenerPorIds(idsFeriantes)
                        .forEach(f -> emailService.enviarEmail(f.getEmailFeriante(), "Mensaje Feria", mensaje));

            if (idsCarritos != null)
                carritoService.obtenerPorIds(idsCarritos)
                        .forEach(c -> emailService.enviarEmail(c.getEmailCarrito(), "Mensaje Feria", mensaje));
        }

        if (enviarSms) {
            if (idsFeriantes != null)
                feriantesService.obtenerPorIds(idsFeriantes)
                        .forEach(f -> twilioService.enviarSms(f.getCelularFeriante(), mensaje));

            if (idsCarritos != null)
                carritoService.obtenerPorIds(idsCarritos)
                        .forEach(c -> twilioService.enviarSms(c.getCelularCarrito(), mensaje));
        }
    }
}
