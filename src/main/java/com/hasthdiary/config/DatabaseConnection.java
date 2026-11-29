package com.hasthdiary.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexión JDBC hacia la base de datos MySQL hasth_diary_db.
 * Estándar de codificación: clases PascalCase, constantes UPPER_SNAKE_CASE.
 */
public final class DatabaseConnection {

    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/hasth_diary_db?useSSL=false&serverTimezone=America/Bogota";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";

    private DatabaseConnection() {
        // Clase utilitaria no instanciable
    }

    public static Connection getConnection() throws SQLException {
        String url = System.getenv().getOrDefault("HASTH_DB_URL", DEFAULT_URL);
        String user = System.getenv().getOrDefault("HASTH_DB_USER", DEFAULT_USER);
        String password = System.getenv().getOrDefault("HASTH_DB_PASSWORD", DEFAULT_PASSWORD);
        return DriverManager.getConnection(url, user, password);
    }
}
