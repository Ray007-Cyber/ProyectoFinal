package com.example.proyectofinalfx.model;

public class Producto {
    private String nombre;
    private String marca;
    private String categoria;
    private double precio;
    private int cantidadDisponible;

    // Constructor, getters y setters
    public Producto(String nombre, String marca, String categoria, double precio, int cantidadDisponible) {
        this.nombre = nombre;
        this.marca = marca;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }

    // Getters y setters
    // ...
}