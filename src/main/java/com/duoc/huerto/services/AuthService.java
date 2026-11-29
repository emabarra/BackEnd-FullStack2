package com.duoc.huerto.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.duoc.huerto.model.entities.TiposUsuarios;
import com.duoc.huerto.model.entities.Usuarios;
import com.duoc.huerto.model.request.AuthResponse;
import com.duoc.huerto.model.request.LoginRequest;
import com.duoc.huerto.repositories.TiposUsuariosRepository;
import com.duoc.huerto.repositories.UsuariosRepository;
import com.duoc.huerto.security.JwtService;

@Service
public class AuthService {

    @Autowired
    private UsuariosRepository usuariosRepository;

    @Autowired
    private TiposUsuariosRepository tiposUsuariosRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    // devuelve false si el username ya existe
    public boolean registrar(LoginRequest request) {
        if (usuariosRepository.existsByUsername(request.getUsername())) {
            return false;
        }

        Usuarios usuario = new Usuarios();
        usuario.setUsername(request.getUsername());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));

        if (request.getRut_usuario() != null && !request.getRut_usuario().isBlank()) {
            String raw = request.getRut_usuario().trim();
            String cuerpo = raw.contains("-") ? raw.split("-")[0] : raw;
            String soloNumeros = cuerpo.replaceAll("[^0-9]", "");
            if (!soloNumeros.isEmpty()) {
                usuario.setRut_usuario(Integer.parseInt(soloNumeros));
            }
        }

        usuario.setNombre_usuario(request.getNombre_usuario());
        usuario.setApellidos_usuario(request.getApellidos_usuario());
        usuario.setCorreo_usuario(request.getCorreo_usuario());
        usuario.setRegion_usuario(request.getRegion_usuario());
        usuario.setComuna_usuario(request.getComuna_usuario());
        usuario.setDireccion_usuario(request.getDireccion_usuario());

        TiposUsuarios tipo = null;

        if (request.getId_tipoUsuario() != null) {
            tipo = tiposUsuariosRepository.findById(request.getId_tipoUsuario()).orElse(null);
        } else if (request.getTipo_usuario() != null && !request.getTipo_usuario().isBlank()) {
            tipo = tiposUsuariosRepository.findAll().stream()
                    .filter(t -> t.getCategoria_usuario() != null
                            && t.getCategoria_usuario().equalsIgnoreCase(request.getTipo_usuario().trim()))
                    .findFirst()
                    .orElse(null);
        }

        if (tipo == null) {
            tipo = tiposUsuariosRepository.findById(1)
                    .orElseGet(() -> tiposUsuariosRepository.findAll().stream()
                            .filter(t -> t.getCategoria_usuario() != null
                                    && t.getCategoria_usuario().equalsIgnoreCase("Cliente"))
                            .findFirst()
                            .orElse(null));
        }

        usuario.setTiposUsuario(tipo);

        usuariosRepository.save(usuario);
        return true;
    }

    // devuelve null si las credenciales no son validas
    public AuthResponse login(LoginRequest request) {
        Usuarios usuario = usuariosRepository.findByUsername(request.getUsername()).orElse(null);
        if (usuario == null || !passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            return null;
        }
        String token = jwtService.generarToken(usuario.getUsername());
        return new AuthResponse(token, "Bearer", jwtService.getExpiracionSegundos());
    }
}