package com.proyecto.modulo.service;

import com.proyecto.modulo.model.Usuario;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Capa de servicio que encapsula la logica de negocio para la gestion de usuarios.
 */
@Service
public class UsuarioService {

    // Almacenamiento en memoria para pruebas rapidas del modulo
    private final List<Usuario> usuarios = new ArrayList<>();
    private final AtomicLong contadorId = new AtomicLong(1);

    public UsuarioService() {
        // Usuario inicial de ejemplo
        usuarios.add(new Usuario(contadorId.getAndIncrement(), "Yeison Andres Barbosa", "yeisonandre03@gmail.com", "Administrador"));
    }

    /**
     * Retorna todos los usuarios registrados.
     */
    public List<Usuario> obtenerTodos() {
        return usuarios;
    }

    /**
     * Registra un nuevo usuario asignandole un identificador unico.
     */
    public Usuario registrarUsuario(Usuario nuevoUsuario) {
        nuevoUsuario.setIdUsuario(contadorId.getAndIncrement());
        usuarios.add(nuevoUsuario);
        return nuevoUsuario;
    }

    /**
     * Elimina un usuario segun su identificador.
     */
    public boolean eliminarUsuario(Long idUsuario) {
        return usuarios.removeIf(u -> u.getIdUsuario().equals(idUsuario));
    }
}
