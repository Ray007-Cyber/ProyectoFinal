package com.example.proyectofinalfx;

import com.example.proyectofinalfx.model.GestorUsuarios;
import com.example.proyectofinalfx.model.Usuario;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class GestionUsuariosController {

    @FXML private TableView<Usuario> usuariosTable;
    @FXML private TableColumn<Usuario, String> nombreUsuarioColumn;
    @FXML private TableColumn<Usuario, String> nombreColumn;
    @FXML private TableColumn<Usuario, String> apellidoColumn;
    @FXML private TableColumn<Usuario, String> telefonoColumn;
    @FXML private TableColumn<Usuario, String> emailColumn;

    private GestorUsuarios gestorUsuarios;

    public void setGestorUsuarios(GestorUsuarios gestorUsuarios) {
        this.gestorUsuarios = gestorUsuarios;
        cargarUsuarios();
    }

    @FXML
    public void initialize() {
        nombreUsuarioColumn.setCellValueFactory(new PropertyValueFactory<>("nombreUsuario"));
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        apellidoColumn.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        telefonoColumn.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
    }

    private void cargarUsuarios() {
        usuariosTable.setItems(FXCollections.observableArrayList(gestorUsuarios.obtenerTodosLosUsuarios()));
    }

    @FXML
    protected void onEditarUsuarioClick() {
        Usuario usuarioSeleccionado = usuariosTable.getSelectionModel().getSelectedItem();
        if (usuarioSeleccionado != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("editar-usuario-view.fxml"));
                Parent root = loader.load();

                EditarUsuarioController editarUsuarioController = loader.getController();
                editarUsuarioController.setGestorUsuarios(gestorUsuarios);
                editarUsuarioController.setUsuario(usuarioSeleccionado);
                editarUsuarioController.setGestionUsuariosController(this);

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setTitle("Editar Usuario");
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
                // Mostrar un mensaje de error
            }
        }
    }

    @FXML
    protected void onEliminarUsuarioClick() {
        Usuario usuarioSeleccionado = usuariosTable.getSelectionModel().getSelectedItem();
        if (usuarioSeleccionado != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmar eliminación");
            alert.setHeaderText(null);
            alert.setContentText("¿Está seguro que desea eliminar el usuario " + usuarioSeleccionado.getNombreUsuario() + "?");

            alert.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    gestorUsuarios.eliminarUsuario(usuarioSeleccionado.getNombreUsuario());
                    cargarUsuarios();
                }
            });
        }
    }

    @FXML
    protected void onVolverClick() {
        Stage stage = (Stage) usuariosTable.getScene().getWindow();
        stage.close();
    }

    public void actualizarTabla() {
        cargarUsuarios();
    }
}