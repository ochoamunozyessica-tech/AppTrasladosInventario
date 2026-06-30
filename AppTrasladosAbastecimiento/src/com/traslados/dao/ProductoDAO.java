package com.traslados.dao;

import com.traslados.conexion.ConexionBD;
import com.traslados.modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class ProductoDAO {

    // INSERTAR
    public boolean insertarProducto(Producto p) {

        String sql = "INSERT INTO productos(nombre, cantidad, ubicacion) VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setInt(2, p.getCantidad());
            ps.setString(3, p.getUbicacion());

            ps.executeUpdate();

            System.out.println("✔ Producto insertado correctamente");

            return true;

        } catch (Exception e) {
            System.out.println("Error INSERT: " + e.getMessage());
            return false;
        }
    }

    // LISTAR
    public void listarProductos() {

        String sql = "SELECT * FROM productos";

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("=== LISTADO DE PRODUCTOS ===");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id_producto") + " | " +
                        rs.getString("nombre") + " | " +
                        rs.getInt("cantidad") + " | " +
                        rs.getString("ubicacion")
                );
            }

        } catch (Exception e) {
            System.out.println("Error SELECT: " + e.getMessage());
        }
    }
}