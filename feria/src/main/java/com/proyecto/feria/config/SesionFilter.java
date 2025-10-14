package com.proyecto.feria.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class SesionFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String path = req.getRequestURI();

        // Permitir acceso libre al login y a recursos estáticos
        if (path.startsWith("/login") || path.startsWith("/css") ||
                path.startsWith("/js") || path.startsWith("/images")) {
            chain.doFilter(request, response);
            return;
        }

        // Verificar si el usuario está logueado
        if (session != null && session.getAttribute("usuarioLogueado") != null) {
            chain.doFilter(request, response); // permitir acceso
        } else {
            res.sendRedirect("/login"); // redirigir si no hay sesión
        }
    }
}
