package com.example.proyectofinalfx;

import com.example.proyectofinalfx.model.GestorUsuarios;
import com.example.proyectofinalfx.model.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditarUsuarioController {
    @FXML private TextField nombreUsuarioField;
    @FXML private TextField nombreField;
    @FXML private TextField apellidoField;
    @FXML private TextField telefonoField;
    @FXML private TextField emailField;
    @FXML private PasswordField contrasenaField;

    private GestorUsuarios gestorUsuarios;
    private Usuario usuarioActual;
    private GestionUsuariosController gestionUsuariosController;

    public void setGestorUsuarios(GestorUsuarios gestorUsuarios) {
        this.gestorUsuarios = gestorUsuarios;
    }

    public void setUsuario(Usuario usuario) {
        this.usuarioActual = usuario;
        nombreUsuarioField.setText(usuario.getNombreUsuario());
        nombreField.setText(usuario.getNombre());
        apellidoField.setText(usuario.getApellido());
        telefonoField.setText(usuario.getTelefono());
        emailField.setText(usuario.getEmail());
    }

    public void setGestionUsuariosController(GestionUsuariosController controller) {
        this.gestionUsuariosController = controller;
    }

    @FXML
    protected void onGuardarClick() {
        if (camposVacios()) {
            mostrarError("Todos los campos son obligatorios.");
            return;
        }

        if (!emailValido(emailField.getText())) {
            mostrarError("El correo electrónico no es válido.");
            return;
        }

        usuarioActual.setNombre(nombreField.getText());
        usuarioActual.setApellido(apellidoField.getText());
        usuarioActual.setTelefono(telefonoField.getText());
        usuarioActual.setEmail(emailField.getText());
        
        if (!contrasenaField.getText().isEmpty()) {
            usuarioActual.setContrasena(contrasenaField.getText());
        }

        gestorUsuarios.actualizarUsuario(usuarioActual);
        gestionUsuariosController.actualizarTabla();
        cerrarVentana();
    }

    @FXML
    protected void onCancelarClick() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) nombreUsuarioField.getScene().getWindow();
        stage.close();
    }

    private boolean camposVacios() {
        return nombreField.getText().isEmpty() ||
               apellidoField.getText().isEmpty() ||
               telefonoField.getText().isEmpty() ||
               emailField.getText().isEmpty();
    }

    private boolean emailValido(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return email.matches(emailRegex);
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}