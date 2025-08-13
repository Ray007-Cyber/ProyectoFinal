module com.example.proyectofinalfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.dlsc.formsfx;
    requires com.fasterxml.jackson.databind;

    opens com.example.proyectofinalfx to javafx.fxml;
    exports com.example.proyectofinalfx;
}