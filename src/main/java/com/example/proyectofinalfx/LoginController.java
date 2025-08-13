package com.example.proyectofinalfx;

import com.example.proyectofinalfx.model.GestorUsuarios;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    @FXML private TextField usuarioField;
    @FXML private PasswordField contrasenaField;
    @FXML private Label mensajeLabel;

    private GestorUsuarios gestorUsuarios = new GestorUsuarios();

    @FXML
    protected void onLoginButtonClick() {
        String usuario = usuarioField.getText();
        String contrasena = contrasenaField.getText();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            mensajeLabel.setText("Debe ingresar su usuario y contraseña.");
            return;
        }

        if (gestorUsuarios.autenticarUsuario(usuario, contrasena)) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("main-view.fxml"));
                Parent root = loader.load();

                MainController mainController = loader.getController();
                mainController.setGestorUsuarios(gestorUsuarios);

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setTitle("Sistema de Gestión de Almacén");
                stage.show();

                // Cerrar la ventana de login
                ((Stage) usuarioField.getScene().getWindow()).close();
            } catch (IOException e) {
                e.printStackTrace();
                mensajeLabel.setText("Error al abrir la ventana principal.");
            }
        } else {
            mensajeLabel.setText("Usuario o contraseña incorrectos.");
        }
    }

    @FXML
    protected void onRegisterButtonClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("registro-view.fxml"));
            Parent root = loader.load();

            RegistroController registroController = loader.getController();
            registroController.setGestorUsuarios(gestorUsuarios);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Registro de Usuario");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            mensajeLabel.setText("Error al abrir la ventana de registro.");
        }
    }
}