package com.proyecto.modulo.model;

/**
 * Clase modelo que representa la entidad Usuario del sistema.
 * Sigue estandares de nombramiento PascalCase para clase y camelCase para atributos.
 */
public class Usuario {

    private Long idUsuario;
    private String nombreCompleto;
    private String correoElectronico;
    private String rol;

    // Constructor vacio requerido para serializacion JSON
    public Usuario() {
    }

    // Constructor con parametros para inicializar la entidad
    public Usuario(Long idUsuario, String nombreCompleto, String correoElectronico, String rol) {
        this.idUsuario = idUsuario;
        this.nombreCompleto = nombreCompleto;
        this.correoElectronico = correoElectronico;
        this.rol = rol;
    }

    // Metodos Getters y Setters
    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}
