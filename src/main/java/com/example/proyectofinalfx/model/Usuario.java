package com.example.proyectofinalfx.model;

public class Usuario {
    private String nombreUsuario;
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;
    private String contrasena;

    // Constructor, getters y setters
    public Usuario(String nombreUsuario, String nombre, String apellido, String telefono, String email, String contrasena) {
        this.nombreUsuario = nombreUsuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
        this.contrasena = contrasena;
    }

    // Getters y setters (omitidos por brevedad)
}