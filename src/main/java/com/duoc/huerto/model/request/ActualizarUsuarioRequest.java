package com.duoc.huerto.model.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ActualizarUsuarioRequest {
    @NotNull
    private Integer id_usuarios;

    private String rut_usuario;
    private String nombre_usuario;
    private String apellidos_usuario;
    private String correo_usuario;
    private String region_usuario;
    private String comuna_usuario;
    private String direccion_usuario;
    private String username;
    private String password;
    private Integer id_tipoUsuario;
    private String tipo_usuario;
}