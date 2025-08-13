package com.example.proyectofinalfx;

import com.example.proyectofinalfx.model.GestorProductos;
import com.example.proyectofinalfx.model.Producto;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class GestionProductosController {

    @FXML private TableView<Producto> productosTable;
    @FXML private TableColumn<Producto, String> nombreColumn;
    @FXML private TableColumn<Producto, String> marcaColumn;
    @FXML private TableColumn<Producto, String> categoriaColumn;
    @FXML private TableColumn<Producto, Double> precioColumn;
    @FXML private TableColumn<Producto, Integer> cantidadColumn;

    private GestorProductos gestorProductos;

    public void setGestorProductos(GestorProductos gestorProductos) {
        this.gestorProductos = gestorProductos;
        cargarProductos();
    }

    @FXML
    public void initialize() {
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        marcaColumn.setCellValueFactory(new PropertyValueFactory<>("marca"));
        categoriaColumn.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        precioColumn.setCellValueFactory(new PropertyValueFactory<>("precio"));
        cantidadColumn.setCellValueFactory(new PropertyValueFactory<>("cantidadDisponible"));
    }

    private void cargarProductos() {
        productosTable.setItems(FXCollections.observableArrayList(gestorProductos.obtenerTodosLosProductos()));
    }

    @FXML
    protected void onNuevoProductoClick() {
        abrirVentanaEditarProducto(null);
    }

    @FXML
    protected void onEditarProductoClick() {
        Producto productoSeleccionado = productosTable.getSelectionModel().getSelectedItem();
        if (productoSeleccionado != null) {
            abrirVentanaEditarProducto(productoSeleccionado);
        }
    }

    private void abrirVentanaEditarProducto(Producto producto) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("editar-producto-view.fxml"));
            Parent root = loader.load();

            EditarProductoController editarProductoController = loader.getController();
            editarProductoController.setGestorProductos(gestorProductos);
            editarProductoController.setProducto(producto);
            editarProductoController.setGestionProductosController(this);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle(producto == null ? "Nuevo Producto" : "Editar Producto");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            // Mostrar un mensaje de error
        }
    }

    @FXML
    protected void onEliminarProductoClick() {
        Producto productoSeleccionado = productosTable.getSelectionModel().getSelectedItem();
        if (productoSeleccionado != null) {
            gestorProductos.eliminarProducto(productoSeleccionado.getNombre());
            cargarProductos();
        }
    }

    @FXML
    protected void onVolverClick() {
        Stage stage = (Stage) productosTable.getScene().getWindow();
        stage.close();
    }

    public void actualizarTabla() {
        cargarProductos();
    }
}