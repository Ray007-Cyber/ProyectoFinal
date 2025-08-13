package com.example.proyectofinalfx.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GestorProductos {
    private List<Producto> productos;

    public GestorProductos() {
        try {
            productos = PersistenciaManager.cargarProductos();
        } catch (IOException e) {
            e.printStackTrace();
            productos = new ArrayList<>();
        }
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public List<Producto> obtenerTodosLosProductos() {
        return new ArrayList<>(productos);
    }

    public boolean actualizarProducto(Producto productoActualizado) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getNombre().equals(productoActualizado.getNombre())) {
                productos.set(i, productoActualizado);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarProducto(String nombreProducto) {
        return productos.removeIf(p -> p.getNombre().equals(nombreProducto));
    }

    public void guardarCambios() {
        try {
            PersistenciaManager.guardarProductos(productos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}