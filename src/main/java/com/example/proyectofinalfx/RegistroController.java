package com.example.proyectofinalfx;

import com.example.proyectofinalfx.model.GestorUsuarios;
import com.example.proyectofinalfx.model.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegistroController {
    @FXML private TextField nombreUsuarioField;
    @FXML private TextField nombreField;
    @FXML private TextField apellidoField;
    @FXML private TextField telefonoField;
    @FXML private TextField emailField;
    @FXML private PasswordField contrasenaField;
    @FXML private PasswordField confirmarContrasenaField;
    @FXML private Label mensajeLabel;

    private GestorUsuarios gestorUsuarios;

    public void setGestorUsuarios(GestorUsuarios gestorUsuarios) {
        this.gestorUsuarios = gestorUsuarios;
    }

    @FXML
    protected void onRegistrarButtonClick() {
        if (camposVacios()) {
            mensajeLabel.setText("Todos los campos son obligatorios.");
            return;
        }

        if (!contrasenaField.getText().equals(confirmarContrasenaField.getText())) {
            mensajeLabel.setText("Las contraseñas no coinciden.");
            return;
        }

        Usuario nuevoUsuario = new Usuario(
            nombreUsuarioField.getText(),
            nombreField.getText(),
            apellidoField.getText(),
            telefonoField.getText(),
            emailField.getText(),
            contrasenaField.getText()
        );

        if (gestorUsuarios.registrarUsuario(nuevoUsuario)) {
            mensajeLabel.setText("Usuario registrado exitosamente.");
            limpiarCampos();
        } else {
            mensajeLabel.setText("El nombre de usuario ya existe.");
        }
    }

    @FXML
    protected void onVolverButtonClick() {
        Stage stage = (Stage) nombreUsuarioField.getScene().getWindow();
        stage.close();
    }

    private boolean camposVacios() {
        return nombreUsuarioField.getText().isEmpty() ||
               nombreField.getText().isEmpty() ||
               apellidoField.getText().isEmpty() ||
               telefonoField.getText().isEmpty() ||
               emailField.getText().isEmpty() ||
               contrasenaField.getText().isEmpty() ||
               confirmarContrasenaField.getText().isEmpty();
    }

    private void limpiarCampos() {
        nombreUsuarioField.clear();
        nombreField.clear();
        apellidoField.clear();
        telefonoField.clear();
        emailField.clear();
        contrasenaField.clear();
        confirmarContrasenaField.clear();
    }
}