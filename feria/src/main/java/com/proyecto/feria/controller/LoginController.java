package com.proyecto.feria.controller;

import com.proyecto.feria.Model.Feria;
import com.proyecto.feria.Model.Usuario;
import com.proyecto.feria.service.UsuarioService;
import com.proyecto.feria.service.FeriaService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private FeriaService feriaService;
    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/login")
    public String mostrarLogin(Model model) {
        return "login";
    }

    @PostMapping("/login")
    public String procesarLogin(@RequestParam String nombreUsuario,
            @RequestParam String password,
            Model model,
            HttpSession session) {

        String resultado = usuarioService.verificarCredenciales(nombreUsuario, password);

        switch (resultado) {
            case "USUARIO_NO_ENCONTRADO":
                model.addAttribute("error", "El usuario no existe.");
                return "login";
            case "USUARIO_BLOQUEADO":
                model.addAttribute("error", "El usuario está bloqueado. Contacte al administrador.");
                return "login";
            case "CONTRASEÑA_INCORRECTA":
                model.addAttribute("error", "Contraseña incorrecta. Intente nuevamente.");
                return "login";
            case "LOGIN_EXITOSO":
                // ✅ Guardar el usuario en la sesión
                Usuario usuario = usuarioService.obtenerPorNombre(nombreUsuario);
                session.setAttribute("usuarioLogueado", usuario);
                return "redirect:/inicio";
            default:
                model.addAttribute("error", "Error desconocido.");
                return "login";
        }
    }

    @GetMapping("/inicio")
    public String inicio(Model model, HttpSession session) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
        model.addAttribute("usuario", usuario);
        List<Feria> ultimasFerias = feriaService.ultimasFerias();
        model.addAttribute("ultimasFerias", ultimasFerias);
        return "inicio";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout";
    }

}
