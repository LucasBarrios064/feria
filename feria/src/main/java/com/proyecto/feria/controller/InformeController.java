package com.proyecto.feria.controller;

import com.proyecto.feria.Model.Feria;
import com.proyecto.feria.service.FeriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/informes")
public class InformeController {

    @Autowired
    private FeriaService feriaService;

    @GetMapping
    public String mostrarFormulario(Model model) {
        model.addAttribute("ferias", feriaService.listarFerias());
        return "informe_formulario";
    }

    @PostMapping("/generar")
    public String generarInforme(
            @RequestParam("fechaDesde") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaDesde,
            @RequestParam("fechaHasta") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaHasta,
            Model model) {

        List<Feria> ferias = feriaService.obtenerPorRangoFechas(fechaDesde, fechaHasta);

        int totalFerias = ferias.size();
        int totalParticipantes = ferias.stream().mapToInt(f -> f.getFeriantes().size()).sum();
        double promedioParticipantes = totalFerias > 0 ? (double) totalParticipantes / totalFerias : 0;
        double gastoTotal = ferias.stream().mapToDouble(Feria::getGastos).sum();
        double gastoPromedio = totalFerias > 0 ? gastoTotal / totalFerias : 0;
        var rankingFeriantes = feriaService.obtenerRankingFeriantes(ferias);

        model.addAttribute("ferias", ferias);
        model.addAttribute("totalFerias", totalFerias);
        model.addAttribute("totalParticipantes", totalParticipantes);
        model.addAttribute("promedioParticipantes", Math.round(promedioParticipantes * 10.0) / 10.0);
        model.addAttribute("gastoTotal", Math.round(gastoTotal * 100.0) / 100.0);
        model.addAttribute("gastoPromedio", Math.round(gastoPromedio * 100.0) / 100.0);
        model.addAttribute("fechaDesde", fechaDesde);
        model.addAttribute("fechaHasta", fechaHasta);
        model.addAttribute("rankingFeriantes", rankingFeriantes);

        return "informe_resultado";
    }
}
