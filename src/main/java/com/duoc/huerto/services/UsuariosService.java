package com.duoc.huerto.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.duoc.huerto.model.entities.TiposUsuarios;
import com.duoc.huerto.model.entities.Usuarios;
import com.duoc.huerto.model.request.ActualizarUsuarioRequest;
import com.duoc.huerto.model.request.AgregarUsuarioRequest;
import com.duoc.huerto.repositories.TiposUsuariosRepository;
import com.duoc.huerto.repositories.UsuariosRepository;

@Service
public class UsuariosService {

    @Autowired
    private UsuariosRepository usuariosRepository;

    @Autowired
    private TiposUsuariosRepository tiposUsuariosRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private int parsearRut(String rutRaw) {
        if (rutRaw == null || rutRaw.isBlank()) {
            return 0;
        }
        String raw = rutRaw.trim();
        String cuerpo = raw.contains("-") ? raw.split("-")[0] : raw;
        String soloNumeros = cuerpo.replaceAll("[^0-9]", "");
        if (soloNumeros.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(soloNumeros);
    }

    private TiposUsuarios resolverTipoUsuario(Integer idTipoUsuario, String tipoUsuario) {
        if (idTipoUsuario != null) {
            TiposUsuarios tipo = tiposUsuariosRepository.findById(idTipoUsuario).orElse(null);
            if (tipo != null) {
                return tipo;
            }
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tipo de Usuario no encontrado por ID.");
        }

        if (tipoUsuario != null && !tipoUsuario.isBlank()) {
            return tiposUsuariosRepository.findAll().stream()
                    .filter(t -> t.getCategoria_usuario() != null
                            && t.getCategoria_usuario().equalsIgnoreCase(tipoUsuario.trim()))
                    .findFirst()
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Tipo de Usuario no encontrado por nombre."));
        }

        return null;
    }

    // Obtener todos los usuarios
    public List<Usuarios> obtenerTodosLosUsuarios() {
        return usuariosRepository.findAll();
    }

    // Buscar usuario por ID
    public Usuarios obtenerUsuarioPorId(int idUsuario) {
        Usuarios usuario = usuariosRepository.findById(idUsuario).orElse(null);
        if (usuario == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado.");
        }
        return usuario;
    }

    // Agregar usuario (permite asignar rol/tipo desde admin)
    public Usuarios agregarUsuario(AgregarUsuarioRequest request) {
        if (usuariosRepository.existsByUsername(request.getUsername().trim())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El username ya existe.");
        }

        Usuarios nuevo = new Usuarios();
        nuevo.setRut_usuario(parsearRut(request.getRut_usuario()));
        nuevo.setNombre_usuario(request.getNombre_usuario());
        nuevo.setApellidos_usuario(request.getApellidos_usuario());
        nuevo.setCorreo_usuario(request.getCorreo_usuario());
        nuevo.setRegion_usuario(request.getRegion_usuario());
        nuevo.setComuna_usuario(request.getComuna_usuario());
        nuevo.setDireccion_usuario(request.getDireccion_usuario());
        nuevo.setUsername(request.getUsername().trim());
        nuevo.setPassword(passwordEncoder.encode(request.getPassword()));

        TiposUsuarios tipo = resolverTipoUsuario(request.getId_tipoUsuario(), request.getTipo_usuario());
        if (tipo == null) {
            tipo = tiposUsuariosRepository.findById(1).orElse(null);
        }
        nuevo.setTiposUsuario(tipo);

        return usuariosRepository.save(nuevo);
    }

    // Actualizar usuario
    public Usuarios actualizarUsuario(ActualizarUsuarioRequest request) {
        Usuarios usuario = usuariosRepository.findById(request.getId_usuarios()).orElse(null);
        if (usuario == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado.");
        }

        if (request.getRut_usuario() != null) {
            usuario.setRut_usuario(parsearRut(request.getRut_usuario()));
        }
        if (request.getNombre_usuario() != null) {
            usuario.setNombre_usuario(request.getNombre_usuario());
        }
        if (request.getApellidos_usuario() != null) {
            usuario.setApellidos_usuario(request.getApellidos_usuario());
        }
        if (request.getCorreo_usuario() != null) {
            usuario.setCorreo_usuario(request.getCorreo_usuario());
        }
        if (request.getRegion_usuario() != null) {
            usuario.setRegion_usuario(request.getRegion_usuario());
        }
        if (request.getComuna_usuario() != null) {
            usuario.setComuna_usuario(request.getComuna_usuario());
        }
        if (request.getDireccion_usuario() != null) {
            usuario.setDireccion_usuario(request.getDireccion_usuario());
        }
        if (request.getUsername() != null && !request.getUsername().isBlank()) {
            String nuevoUsername = request.getUsername().trim();
            if (!nuevoUsername.equals(usuario.getUsername()) && usuariosRepository.existsByUsername(nuevoUsername)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "El username ya existe.");
            }
            usuario.setUsername(nuevoUsername);
        }
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        TiposUsuarios tipo = resolverTipoUsuario(request.getId_tipoUsuario(), request.getTipo_usuario());
        if (tipo != null) {
            usuario.setTiposUsuario(tipo);
        }

        return usuariosRepository.save(usuario);
    }

    // Eliminar usuario por ID
    public String eliminarUsuario(int idUsuario) {
        if (usuariosRepository.existsById(idUsuario)) {
            usuariosRepository.deleteById(idUsuario);
            return "Usuario eliminado correctamente.";
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado.");
        }
    }
}
