package com.proyecto.feria.service;

import com.proyecto.feria.Model.Usuario;
import com.proyecto.feria.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public String verificarCredenciales(String nombreUsuario, String password) {
        Optional<Usuario> optionalUsuario = usuarioRepository.findByNombreUsuario(nombreUsuario);

        if (optionalUsuario.isEmpty()) {
            return "USUARIO_NO_ENCONTRADO";
        }

        Usuario usuario = optionalUsuario.get();

        if (usuario.isBloqueado()) {
            return "USUARIO_BLOQUEADO";
        }

        if (!usuario.getPassword().equals(password)) {
            int nuevosIntentos = usuario.getIntentosFallidos() + 1;
            usuario.setIntentosFallidos(nuevosIntentos);

            if (nuevosIntentos >= 3) {
                usuario.setBloqueado(true);
            }

            usuarioRepository.save(usuario);
            return "CONTRASEÑA_INCORRECTA";
        }

        // Si la contraseña es correcta, reiniciamos intentos
        usuario.setIntentosFallidos(0);
        usuarioRepository.save(usuario);

        return "LOGIN_EXITOSO";
    }

    public Usuario obtenerPorNombre(String nombreUsuario) {
        return usuarioRepository.findByNombreUsuario(nombreUsuario).orElse(null);
    }

}
