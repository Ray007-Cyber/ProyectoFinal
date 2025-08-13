package com.example.proyectofinalfx;

import com.example.proyectofinalfx.model.GestorUsuarios;
import com.example.proyectofinalfx.model.GestorProductos;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    private GestorUsuarios gestorUsuarios;
    private GestorProductos gestorProductos;

    public void setGestorUsuarios(GestorUsuarios gestorUsuarios) {
        this.gestorUsuarios = gestorUsuarios;
    }

    public void setGestorProductos(GestorProductos gestorProductos) {
        this.gestorProductos = gestorProductos;
    }

    @FXML
    protected void onGestionUsuariosClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("gestion-usuarios-view.fxml"));
            Parent root = loader.load();

            GestionUsuariosController gestionUsuariosController = loader.getController();
            gestionUsuariosController.setGestorUsuarios(gestorUsuarios);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Gestión de Usuarios");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            // Mostrar un mensaje de error
        }
    }

    @FXML
    protected void onGestionProductosClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("gestion-productos-view.fxml"));
            Parent root = loader.load();

            GestionProductosController gestionProductosController = loader.getController();
            gestionProductosController.setGestorProductos(gestorProductos);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Gestión de Productos");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            // Mostrar un mensaje de error
        }
    }

    @FXML
    protected void onCerrarSesionClick(javafx.event.ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
        // Aquí deberías abrir nuevamente la ventana de login
    }
}