package com.example.proyectofinalfx.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaManager {
    private static final String USUARIOS_FILE = "usuarios.json";
    private static final String PRODUCTOS_FILE = "productos.json";
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static void guardarUsuarios(List<Usuario> usuarios) throws IOException {
        objectMapper.writeValue(new File(USUARIOS_FILE), usuarios);
    }

    public static List<Usuario> cargarUsuarios() throws IOException {
        File file = new File(USUARIOS_FILE);
        if (file.exists()) {
            CollectionType listType = objectMapper.getTypeFactory().constructCollectionType(ArrayList.class, Usuario.class);
            return objectMapper.readValue(file, listType);
        }
        return new ArrayList<>();
    }

    public static void guardarProductos(List<Producto> productos) throws IOException {
        objectMapper.writeValue(new File(PRODUCTOS_FILE), productos);
    }

    public static List<Producto> cargarProductos() throws IOException {
        File file = new File(PRODUCTOS_FILE);
        if (file.exists()) {
            CollectionType listType = objectMapper.getTypeFactory().constructCollectionType(ArrayList.class, Producto.class);
            return objectMapper.readValue(file, listType);
        }
        return new ArrayList<>();
    }
}