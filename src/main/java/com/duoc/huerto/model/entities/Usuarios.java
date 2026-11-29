package com.duoc.huerto.model.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity 
@Data 
@Table(name = "usuarios")
public class Usuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_usuarios; 

    @Column(nullable = true)
    private int rut_usuario;

    @Column(nullable = true)
    private String nombre_usuario, apellidos_usuario, correo_usuario, region_usuario, comuna_usuario;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;
    
    @ManyToOne 
    @JoinColumn(name = "id_tipo_usuario", nullable = true)
    private TiposUsuarios tiposUsuario;
    
    @Column(nullable = true)
    private String direccion_usuario;
}
