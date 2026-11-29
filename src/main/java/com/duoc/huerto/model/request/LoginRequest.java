package com.duoc.huerto.model.request;

import lombok.Data;

@Data
public class LoginRequest {
    private int id;
    private String rut_usuario;
    private String nombre_usuario;
    private String apellidos_usuario;
    private String correo_usuario;
    private String region_usuario;
    private String comuna_usuario;
    private String username;
    private String password;
    private Integer id_tipoUsuario;
    private String tipo_usuario;
    private String direccion_usuario;
}
