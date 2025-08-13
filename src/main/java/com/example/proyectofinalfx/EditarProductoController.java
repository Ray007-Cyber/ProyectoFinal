package com.example.proyectofinalfx;

import com.example.proyectofinalfx.model.GestorProductos;
import com.example.proyectofinalfx.model.Producto;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditarProductoController {
    @FXML private TextField nombreField;
    @FXML private TextField marcaField;
    @FXML private TextField categoriaField;
    @FXML private TextField precioField;
    @FXML private TextField cantidadField;

    private GestorProductos gestorProductos;
    private Producto productoActual;
    private GestionProductosController gestionProductosController;
    private boolean esNuevoProducto;

    public void setGestorProductos(GestorProductos gestorProductos) {
        this.gestorProductos = gestorProductos;
    }

    public void setProducto(Producto producto) {
        this.productoActual = producto;
        this.esNuevoProducto = (producto == null);
        if (!esNuevoProducto) {
            nombreField.setText(producto.getNombre());
            marcaField.setText(producto.getMarca());
            categoriaField.setText(producto.getCategoria());
            precioField.setText(String.valueOf(producto.getPrecio()));
            cantidadField.setText(String.valueOf(producto.getCantidadDisponible()));
        }
    }

    public void setGestionProductosController(GestionProductosController controller) {
        this.gestionProductosController = controller;
    }

    @FXML
    protected void onGuardarClick() {
        String nombre = nombreField.getText();
        String marca = marcaField.getText();
        String categoria = categoriaField.getText();
        double precio = Double.parseDouble(precioField.getText());
        int cantidad = Integer.parseInt(cantidadField.getText());

        if (esNuevoProducto) {
            Producto nuevoProducto = new Producto(nombre, marca, categoria, precio, cantidad);
            gestorProductos.agregarProducto(nuevoProducto);
        } else {
            productoActual.setNombre(nombre);
            productoActual.setMarca(marca);
            productoActual.setCategoria(categoria);
            productoActual.setPrecio(precio);
            productoActual.setCantidadDisponible(cantidad);
            gestorProductos.actualizarProducto(productoActual);
        }

        gestionProductosController.actualizarTabla();
        cerrarVentana();
    }

    @FXML
    protected void onCancelarClick() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) nombreField.getScene().getWindow();
        stage.close();
    }
}