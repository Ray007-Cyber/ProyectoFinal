package com.example.proyectofinalfx.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Cambia estos valores según tu configuración de SQL Server
    private static final String SERVER_NAME = "tu_servidor";
    private static final String DATABASE_NAME = "tu_base_de_datos";
    private static final String USERNAME = "tu_usuario";
    private static final String PASSWORD = "tu_contraseña";

    // URL de conexión para SQL Server
    private static final String CONNECTION_URL = String.format(
        "jdbc:sqlserver://%s:1433;databaseName=%s;user=%s;password=%s;encrypt=true;trustServerCertificate=true;",
        SERVER_NAME, DATABASE_NAME, USERNAME, PASSWORD);

    public static Connection getConnection() throws SQLException {
        try {
            // Asegúrate de que el driver de SQL Server esté cargado
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            
            // Establece la conexión
            return DriverManager.getConnection(CONNECTION_URL);
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQL Server JDBC Driver not found.", e);
        }
    }

    // Método para probar la conexión
    public static void testConnection() {
        try (Connection connection = getConnection()) {
            System.out.println("Conexión exitosa a SQL Server.");
        } catch (SQLException e) {
            System.out.println("Error al conectar a SQL Server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}