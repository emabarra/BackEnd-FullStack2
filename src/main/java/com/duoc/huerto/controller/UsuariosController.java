package com.duoc.huerto.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.duoc.huerto.model.entities.Usuarios;
import com.duoc.huerto.model.request.ActualizarUsuarioRequest;
import com.duoc.huerto.model.request.AgregarUsuarioRequest;
import com.duoc.huerto.services.UsuariosService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RequestMapping("/api/usuarios")
@RestController
public class UsuariosController {

    @Autowired
    private UsuariosService usuariosService;

    @GetMapping("")
    public List<Usuarios> obtenerTodosUsuarios() {
        return usuariosService.obtenerTodosLosUsuarios();
    }

    @GetMapping("/{idUsuario}")
    public EntityModel<Usuarios> obtenerUsuarioPorId(@PathVariable int idUsuario) {
        Usuarios usuario = usuariosService.obtenerUsuarioPorId(idUsuario);
        Link selfLink = linkTo(methodOn(UsuariosController.class).obtenerTodosUsuarios())
                .withRel("Obtener-todos-los-usuarios");
        Link eliminarLink = linkTo(UsuariosController.class)
                .slash(idUsuario)
                .withRel("Eliminar-usuario-por-id");

        return EntityModel.of(usuario, selfLink, eliminarLink);
    }

    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    public Usuarios agregarUsuario(@Valid @RequestBody AgregarUsuarioRequest request) {
        return usuariosService.agregarUsuario(request);
    }

    @PutMapping("")
    public Usuarios actualizarUsuario(@Valid @RequestBody ActualizarUsuarioRequest request) {
        return usuariosService.actualizarUsuario(request);
    }

    @DeleteMapping("/{idUsuario}")
    public String eliminarUsuario(@PathVariable int idUsuario) {
        return usuariosService.eliminarUsuario(idUsuario);
    }
}