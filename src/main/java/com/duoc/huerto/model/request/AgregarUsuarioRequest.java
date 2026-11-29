package com.duoc.huerto.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AgregarUsuarioRequest {
    private String rut_usuario;

    @NotBlank
    private String nombre_usuario;

    private String apellidos_usuario;
    private String correo_usuario;
    private String region_usuario;
    private String comuna_usuario;
    private String direccion_usuario;

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    private Integer id_tipoUsuario;
    private String tipo_usuario;
}