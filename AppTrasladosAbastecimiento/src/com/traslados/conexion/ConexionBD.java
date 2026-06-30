package com.traslados.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/traslados_inventario";

    private static final String USUARIO = "root";

    private static final String PASSWORD = "Admin123.";

    public static Connection conectar() {

        Connection conexion = null;

        try {

            conexion = DriverManager.getConnection(
                    URL,
                    USUARIO,
                    PASSWORD);

            System.out.println("Conexión exitosa");

        } catch (SQLException e) {

            System.out.println("Error de conexión: "
                    + e.getMessage());
        }

        return conexion;
    }

    public static class java {

        public java() {
        }
    }
}