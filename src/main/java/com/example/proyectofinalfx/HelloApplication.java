package com.example.proyectofinalfx;

import com.example.proyectofinalfx.model.GestorUsuarios;
import com.example.proyectofinalfx.model.GestorProductos;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private static GestorUsuarios gestorUsuarios;
    private static GestorProductos gestorProductos;

    @Override
    public void start(Stage stage) throws IOException {
        gestorUsuarios = new GestorUsuarios();
        gestorProductos = new GestorProductos();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {
        gestorUsuarios.guardarCambios();
        gestorProductos.guardarCambios();
    }

    public static void main(String[] args) {
        launch();
    }

    public static GestorUsuarios getGestorUsuarios() {
        return gestorUsuarios;
    }

    public static GestorProductos getGestorProductos() {
        return gestorProductos;
    }
}